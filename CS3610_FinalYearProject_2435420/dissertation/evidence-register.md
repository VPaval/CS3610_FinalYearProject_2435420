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


## Entry 4: Implementing Zero-inflated Lognormal Severity model
**Date** 10/12/2026
**Tool** Claude Code
**Context** Implementation of the 'LogNormalMode.java' for severity distribution. I encountered an API error with LogNormalSampling that requires a NormalisedGaussianSampler, the AI helped resolve this through suggestions and explanation of why the proposed fix was neccessary.
**AI Suggestion** Claude AI suggested that a pure lognormal distribution cannot output £0, However, this would inflate the average premium since many real-world incidents cost nothing (e.g. phishing) Claude suggested to implement a coinflip to return exactly 0.0 before sampling the distribution.
**Verified** I read into this suggestion, and discovered this is a common technique called Zero-Inflated distribution, which is what FAIR's loss model uses. This implementation addresses the reporting bias highlighted in my synopsis, where public data e.g. DSIT survey is biased towards reported, materialised outcomes. Fitting a standard Lognormal curve would bias the severity upwards, so treating zero-loss events as a discrete probability mass separate from the continuous loss distribution would correct that over-representation.

