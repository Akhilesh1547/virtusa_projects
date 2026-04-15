from parser import read_log_file
from analyzer import filter_logs, count_errors
from reporter import generate_report
from reporter import add_summary_to_report
from utils import print_file_size

def main():
    log_path = "logs/server.log"
    lines = read_log_file(log_path)
    filtered_logs = filter_logs(lines)
    counts = count_errors(filtered_logs)
    

    print("\nError Summary:")
    for key, value in counts.items():
        print(f"{key}: {value}")
    report_file = generate_report(filtered_logs)
    print_file_size(report_file)
    add_summary_to_report(report_file, counts) 

if __name__ == "__main__":
    main()