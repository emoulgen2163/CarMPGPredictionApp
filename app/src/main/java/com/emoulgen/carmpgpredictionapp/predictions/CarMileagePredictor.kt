package com.emoulgen.carmpgpredictionapp.predictions

import android.content.Context
import com.emoulgen.carmpgpredictionapp.domain.model.Features
import com.emoulgen.carmpgpredictionapp.domain.model.ValidateResults
import org.tensorflow.lite.DataType
import org.tensorflow.lite.Interpreter
import org.tensorflow.lite.support.tensorbuffer.TensorBuffer
import java.nio.ByteBuffer
import java.nio.ByteOrder

// a bridge between tensorflow model and ui
class CarMileagePredictor(context: Context) {
    private var interpreter: Interpreter // the app engine to run tensorflow lite models

    // input and output shapes from the model
    private val inputShape = intArrayOf(1, 9) // 1 target and 9 features
    private val outputShape = intArrayOf(1, 1) // 1 target and 1 output (MPG)

    init {
        val model = loadModelFile(context)
        interpreter = Interpreter(model)
    }

    // feature scaling
    private val featureMeans = floatArrayOf(
        5.471939f, // Cylinders
        194.411990f, // Displacement
        104.469388f, // Horsepower
        2977.584184f, // Weight
        15.541327f, // Acceleration
        75.979592f, // Model Year
        1.576531f, // Origin1
        1.576531f, // Origin2
        1.576531f, // Origin3
    )

    private val featureStds = floatArrayOf(
        1.705783f, // Cylinders
        104.644004f, // Displacement
        38.491160f, // Horsepower
        849.402560f, // Weight
        2.758864f, // Acceleration
        3.683737f, // Model Year
        0.805518f, // Origin1
        0.805518f, // Origin2
        0.805518f // Origin3
    )

    // loading tensorflow model from the app ml folder and preparing it
    // in the specific format tflite interpreter requires
    private fun loadModelFile(context: Context): ByteBuffer {
        val assetFileDescriptor = context.assets.openFd("car_mpg_prediction.tflite")

        // creating the input stream
        val fileInputStream = assetFileDescriptor.createInputStream() // this allows to read the model file as a stream of bytes

        val bytes = fileInputStream.readBytes() // reading the model file as a byte array

        val modelBuffer = ByteBuffer.allocateDirect(bytes.size) // this creates a direct byte buffer outside the normal java heap

        // this ensures the model data is interpreted correctly by the
        // native tensorflow lite code
        // this is important for cross-platform compatibility
        modelBuffer.order(ByteOrder.nativeOrder())

        // copy the model data into buffer
        modelBuffer.put(bytes)

        return modelBuffer
    }

    fun predictMileage(features: Features): Float{
        try {
            // prepare input tensor
            // TensorBuffer creates and manipulates 2d arrays
            // that tflite models understand
            val inputBuffer = TensorBuffer.createFixedSize(inputShape, DataType.FLOAT32) // converts features model to float array

            // features without scaling
            val featuresWithoutScaling = floatArrayOf(
                features.cylinders,
                features.displacement,
                features.horsepower,
                features.weight,
                features.acceleration,
                features.modelYear,
                features.origin1,
                features.origin2,
                features.origin3
            )

            // features with scaling (x - mean) / std
            val featuresWithScaling = floatArrayOf(
                (features.cylinders - featureMeans[0]) / featureStds[0],
                (features.displacement - featureMeans[1]) / featureStds[1],
                (features.horsepower - featureMeans[2]) / featureStds[2],
                (features.weight - featureMeans[3]) / featureStds[3],
                (features.acceleration - featureMeans[4]) / featureStds[4],
                (features.modelYear - featureMeans[5]) / featureStds[5],
                (features.origin1 - featureMeans[6]) / featureStds[6],
                (features.origin2 - featureMeans[7]) / featureStds[7],
                (features.origin3 - featureMeans[8]) / featureStds[8]
            )

            inputBuffer.loadArray(featuresWithScaling)

            // prepare output tensor
            val outputBuffer = TensorBuffer.createFixedSize(outputShape, DataType.FLOAT32) // converts output model to float array

            // run inference
            interpreter.run(inputBuffer.buffer, outputBuffer.buffer)

            // get prediction results
            val results = outputBuffer.floatArray
            val prediction = results[0]

            return prediction

        } catch (e: Exception){
            throw RuntimeException("Error during model inference: ${e.message}")
        }
    }


    fun validateFeatures(features: Features): ValidateResults{
        val errors = mutableListOf<String>()

        if (features.cylinders !in 3f..8f){
            errors.add("Cylinders must be between 3 and 8")
        }

        if (features.displacement !in 68f..455f){
            errors.add("Displacement must be between 68 and 455")
        }

        if (features.horsepower !in 46f..230f){
            errors.add("Horsepower must be between 46 and 230")
        }

        if (features.weight !in 1613f..5140f){
            errors.add("Weight must be between 1613 and 5140")
        }

        if (features.acceleration !in 8f..25f){
            errors.add("Acceleration must be between 8 and 25")
        }

        if (features.modelYear !in 70f..82f){
            errors.add("Model year must be between 70 and 82")
        }

        return ValidateResults(
            isValid = errors.isEmpty(),
            errorMessage = errors
        )

    }
}