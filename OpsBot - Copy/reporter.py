from datetime import datetime
import os

def generate_report(filtered_logs):
    date_str = datetime.now().strftime("%Y-%m-%d")
    filename = f"output/security_alert_{date_str}.txt"
    os.makedirs("output", exist_ok=True)
    with open(filename, "w") as file:
        file.writelines(filtered_logs)
    return filename

def add_summary_to_report(file_path, counts):
    with open(file_path, "a") as file:
        file.write("\n\n SUMMARY  \n")
        for key, value in counts.items():
            file.write(f"{key}: {value}\n")