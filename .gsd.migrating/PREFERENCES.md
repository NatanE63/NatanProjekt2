---
version: 1
mode: solo

# --- KONTROLA ZASOBÓW SUBKRYPCJI ---
# Przy subskrypcji Codex zamiast dolarów ograniczamy liczbę kroków i czas,
# aby automatyczny agent nie wyczerpał Twojego tygodniowego limitu (Weekly Quota).
timeouts:
  soft: 180 # Ostrzeżenie po 3 minutach bez odpowiedzi narzędzia
  idle: 300 # Interwencja po 5 minutach bezczynności
  hard: 1200 # Absolutny limit czasu na jedno zadanie (20 minut)

# --- SYSTEM AUTOMATYKI DLA RUNTIME CODEX ---
reactive_execution:
  enabled: true # Pozwala na współbieżne uruchamianie sub-agentów
  max_parallel: 2 # Bezpieczne dla limitów żądań (rate limits) Codexu
  isolation_mode: "same-tree"

taskIsolation:
  mode: "worktree" # Izolacja Git – tworzy osobne drzewa robocze dla zadań

# --- ROUTING MODELI DLA UKŁADU CODEX ---
# Wykorzystujemy dedykowane modele OpenAI dostępne w Twojej subskrypcji.
# 'reasoning' (low/medium/high) określa głębokość myślenia modelu przed odpowiedzią.
models:
  research:
    model: "gpt-5.4-mini" # Szybki research bez marnowania głównych limitów
    reasoning: "low"
  planning:
    model: "gpt-5.4" # Główny, potężny model do planowania architektury
    reasoning: "high"
  execution:
    model: "gpt-5.3-codex" # Zoptymalizowany pod kątem pisania kodu
    reasoning: "medium"
  execution_simple:
    model: "gpt-5.4-mini"
    reasoning: "low"
  completion:
    model: "gpt-5.4-mini"
    reasoning: "low"
  subagent:
    model: "gpt-5.3-codex"
    reasoning: "medium"

# --- ZARZĄDZANIE SKILLAMI ---
always_use_skills: []
prefer_skills:
  - "debug-like-expert"
avoid_skills: []

# --- INTEGRACJA Z GIT ---
git:
  auto_commit: true # GSD automatycznie opisze i zatwierdzi commity
  auto_push: false # Bezpieczeństwo: Sam decydujesz, kiedy wypchnąć kod do sieci
  main_branch: "main"
---

# Instrukcje Wykonawcze dla Agenta (Custom Instructions)

Wytyczne, których GSD działający na silniku Codex musi bezwzględnie przestrzegać:

1. **Zasada "Test-First":** Przed uznaniem zadania za skończone, uruchom lokalną suitę testową (np. `npm test`, `pytest`). Kod bez przechodzących testów jest uznawany za niekompletny.
2. **Oszczędność kontekstu:** Codex potrafi pochłonąć duże ilości kontekstu. Nie wczytuj całych dużych plików binarnych ani zewnętrznych logów, jeśli nie jest to absolutnie konieczne do wykonania zadania.
3. **Pętle błędów:** Jeśli testy lub kompilacja nie przechodzą, a Ty wykonasz 3 nieudane próby naprawy z rzędu pod tym samym błędem, zatrzymaj się. Zapisz stan problemu dla użytkownika, aby nie marnować limitów subskrypcji (quota tokens).
