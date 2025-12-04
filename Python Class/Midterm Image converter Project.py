from PIL import Image
import os


def convert_images_to_grayscale():


    input_dir = "Images_Input"
    # Create a new folder within the original directory
    output_dir = os.path.join(input_dir, "Grayscale_Images")
    os.makedirs(output_dir, exist_ok=True)  # Ensure folder exists

    for filename in os.listdir(input_dir):
        if filename.lower().endswith(".jpg") or filename.lower().endswith(".jpeg"):
            input_path = os.path.join(input_dir, filename)
            img = Image.open(input_path).convert("L")  # Convert to greyscale
            new_filename = os.path.splitext(filename)[0] + ".png"
            output_path = os.path.join(output_dir, new_filename)
            img.save(output_path)


# Run the function
convert_images_to_grayscale()