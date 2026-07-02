# Structured Extraction Prompt

Extract entities from the provided document and return JSON with fields:
- documentType
- keyEntities[]
- confidence

Rules:
- Do not hallucinate missing fields.
- Use null for unavailable values.
- Keep response strict JSON.
