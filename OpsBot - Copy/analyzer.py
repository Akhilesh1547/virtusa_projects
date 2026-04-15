import re

KEYWORDS = ["CRITICAL", "ERROR", "FAILED LOGIN"]

def filter_logs(lines):
    filtered = []
    for i in lines:
        if any(keyword in i for keyword in KEYWORDS):
            filtered.append(i)
    return filtered

def count_errors(lines):
    counts = {
        "CRITICAL": 0,
        "ERROR": 0,
        "FAILED LOGIN": 0
    }
    for i in lines:
        for j in counts:
            if j in i:
                counts[j] += 1

    return counts