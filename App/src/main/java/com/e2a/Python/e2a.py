
import os

APP_NAME = "E2A"
VERSION = "1.0"

def get_status():
    return (
        "E2A Android Edition\n\n"
        "Version: " + VERSION + "\n"
        "Python: Aktiv\n"
        "Modus: Offline\n\n"
        "Android-App erfolgreich gestartet!"
    )

def get_app_directory():
    return os.environ.get("HOME", "")
  
