import os

def print_file_size(file_path):
    size = os.path.getsize(file_path)
    print(f"Alert file created: {file_path}")
    print(f"File size: {size} bytes")