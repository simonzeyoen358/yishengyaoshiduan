import os
import re

def check_resource(file_path, resource_type, resource_name):
    """检查指定资源是否存在于文件中"""
    try:
        with open(file_path, 'r', encoding='utf-8') as f:
            content = f.read()
        
        # 构建正则表达式匹配模式
        if resource_type == 'color':
            pattern = rf'<color\s+name="{resource_name}">'
        elif resource_type == 'string':
            pattern = rf'<string\s+name="{resource_name}">'
        else:
            return False
        
        return re.search(pattern, content) is not None
    except Exception as e:
        print(f"Error checking {file_path}: {e}")
        return False

# 定义资源文件路径
colors_path = "app/src/main/res/values/colors.xml"
strings_path = "app/src/main/res/values/strings.xml"

# 检查primary_text颜色资源
primary_text_exists = check_resource(colors_path, 'color', 'primary_text')
print(f"primary_text color exists: {primary_text_exists}")

# 检查prescription_confirm字符串资源
prescription_confirm_exists = check_resource(strings_path, 'string', 'prescription_confirm')
print(f"prescription_confirm string exists: {prescription_confirm_exists}")

# 如果两个资源都存在，输出成功消息
if primary_text_exists and prescription_confirm_exists:
    print("\n✅ All requested resources are correctly defined!")
else:
    print("\n❌ Some resources are missing!")
