import xml.etree.ElementTree as ET
import os

def validate_xml_file(file_path, resource_type):
    """验证XML文件格式是否正确，并检查指定资源类型的定义"""
    try:
        # 解析XML文件
        tree = ET.parse(file_path)
        root = tree.getroot()
        
        # 检查根元素是否为resources
        if root.tag != 'resources':
            print(f"❌ Error in {file_path}: Root element must be 'resources'")
            return False
        
        # 收集所有资源名称
        resource_names = []
        for child in root:
            if 'name' in child.attrib:
                resource_names.append(child.attrib['name'])
        
        print(f"✅ {file_path} is valid XML")
        print(f"   Found {len(resource_names)} {resource_type} resources")
        return True, resource_names
        
    except ET.ParseError as e:
        print(f"❌ XML parsing error in {file_path}: {e}")
        return False, []
    except Exception as e:
        print(f"❌ Unexpected error in {file_path}: {e}")
        return False, []

# 定义资源文件路径
colors_path = "app/src/main/res/values/colors.xml"
strings_path = "app/src/main/res/values/strings.xml"

print("=== Validating Resource Files ===\n")

# 验证colors.xml
colors_valid, color_names = validate_xml_file(colors_path, "color")

# 验证strings.xml
strings_valid, string_names = validate_xml_file(strings_path, "string")

print("\n=== Checking Required Resources ===\n")

# 检查primary_text颜色资源
if "primary_text" in color_names:
    print("✅ color/primary_text exists")
else:
    print("❌ color/primary_text does NOT exist")

# 检查patient_title字符串资源
if "patient_title" in string_names:
    print("✅ string/patient_title exists")
else:
    print("❌ string/patient_title does NOT exist")

print("\n=== Final Result ===")
if colors_valid and strings_valid:
    if "primary_text" in color_names and "patient_title" in string_names:
        print("✅ All resources are correctly defined!")
        print("\nSuggestions:")
        print("1. Clean and rebuild the project in Android Studio")
        print("2. Invalidate caches and restart Android Studio if needed")
    else:
        print("❌ Some required resources are missing")
else:
    print("❌ Resource files have formatting errors")
