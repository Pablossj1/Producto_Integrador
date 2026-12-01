import json

with open(r'C:\Users\Pablo\.gemini\antigravity\scratch\FundamentosProgramacion\problems_extracted.json', encoding='utf-8') as f:
    data = json.load(f)

for num in range(1, 103):
    p = data.get(str(num), {})
    cpp = p.get('cpp_code', '')
    e = p.get('enunciado', '')
    has_code = len(cpp) > 30
    print(f"{num:3d}: len={len(cpp):4d} has_code={has_code} | {e[:60]}")
