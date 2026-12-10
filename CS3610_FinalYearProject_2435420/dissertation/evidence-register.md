# AI Usage and Data Extraction Register

## Entry 1: File Structure Creation
- **Purpose** Provided Claude with my Synopsis, and asked it to create a file structure so I can start working 
- **Date** 09/12/2026
- **AI Output** Created the folder structure of the project
- **Verified** I checked file structure, against my plan & approach - everything matched up.

## Entry 2: DSIT Prevalance Extraction
- **Date** 10/12/2026
- **Purpose** To analyse the DSIT Cyber Security Breaches Survey 25/26 for annual prevalance, attack type, organisation structure
- **Tool** Claude / Qwen 
- **AI Output** Micro 1.34%, Small 1.68%, Medium, 3.11%
- **Verified** I looked at the DSIT 2025-26 ODs file, navigated to Table28, Row11, checked script values against AI output
- **Correction** AI initially included 'Large' category, removed this as project is focused on Micro/Small/Medium orgs

## Entry 3: Severity Parameter Derivation
**Date** 10/12/2026
**Tool** Python (self-written script called derive_severity.py)
**Prompt** N/A - Manually written as per supervisor feedback
**Output** Micro+Small = mu6.33, sigma = 2.25
**Verified** - Yes
**Corrections** None
