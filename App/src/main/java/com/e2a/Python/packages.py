
import importlib.util


def check_package(name):
    try:
        available = importlib.util.find_spec(name) is not None

        return {
            "package": name,
            "installed": available
        }

    except (ImportError, ValueError):
        return {
            "package": name,
            "installed": False
        }


def get_packages():
    packages = [
        "os",
        "sys",
        "json",
        "math",
        "random",
        "sqlite3",
        "datetime",
        "pathlib"
    ]

    return [
        check_package(package)
        for package in packages
    ]
  
