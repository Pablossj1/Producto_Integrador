import pypdf
import re
import json

pdf_path = r'C:\Users\Pablo\Downloads\fundamentos-de-programacion-c-mas-de-100-algoritmos.pdf'
reader = pypdf.PdfReader(pdf_path)

full_text = ''
for i, page in enumerate(reader.pages):
    txt = page.extract_text() or ''
    full_text += f'\n===PAGE_{i+1}===\n' + txt

pattern = re.compile(r'Problema\s+n[ºoO\.]*\s*(\d+)', re.IGNORECASE)
matches = list(pattern.finditer(full_text))

problems = {}

for i, m in enumerate(matches):
    num = int(m.group(1))
    if num in problems:
        continue
    start_pos = m.start()
    # find next match of another problem
    next_start = len(full_text)
    for j in range(i + 1, len(matches)):
        if int(matches[j].group(1)) != num:
            next_start = matches[j].start()
            break
            
    chunk = full_text[start_pos:next_start]
    
    # Extract Enunciado
    enunc_m = re.search(r'Enunciado:\s*(.*?)(?=(?:Análisis|Analisis|Diseño|Diseno|Algoritmo|Entrada|Salida|\n\n))', chunk, re.DOTALL)
    enunciado = enunc_m.group(1).strip() if enunc_m else ''
    enunciado = ' '.join(enunciado.split())
    
    # Extract Codificación (C++)
    code_m = re.search(r'(?:Codi[ﬁfi]\s*cación:|#include\s*<iostream>|#include\s*<iostream\.h>)(.*?)(?=(?:Problema|\Z))', chunk, re.DOTALL)
    cpp_code = ''
    if code_m:
        cpp_code = code_m.group(0)
    elif '#include' in chunk:
        idx = chunk.find('#include')
        cpp_code = chunk[idx:]
        
    problems[num] = {
        'num': num,
        'enunciado': enunciado,
        'cpp_code': cpp_code.strip()
    }

print(f"Extracted {len(problems)} problems.")
with open(r'C:\Users\Pablo\.gemini\antigravity\scratch\FundamentosProgramacion\problems_extracted.json', 'w', encoding='utf-8') as f:
    json.dump(problems, f, ensure_ascii=False, indent=2)
print("Saved to problems_extracted.json")
