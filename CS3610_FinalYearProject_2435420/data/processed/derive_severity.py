
# the purpose is to calculate lognormal parameters from published percentiles
# formulas we are using: mu = ln(Median), sigma = (ln(P90) - mu) / 1.2816

import math

def calculate_lognormal_params(median, p90):
    if median <= 0 or p90 <= 0:
        raise ValueError("Median and P90 must be positive.")
    
    mu = math.log(median)
    sigma = (math.log(p90) - mu) / 1.2816 # z score for 90th percentile
    return mu, sigma
# these values are from DSIT table 47, where micro+small are pooled & have an outcome defined
micro_small_median = 560
micro_small_p90 = 10000

mu_ms, sigma_ms = calculate_lognormal_params(micro_small_median, micro_small_p90)
print(f"Micro+Small: mu = {mu_ms:.2f}, sigma = {sigma_ms:.2f}")

# this data is from DSIT table 47, where medium+large are pooled & have an outcome defined
medium_large_median = 570
medium_large_p90 = 83600

mu_ml, sigma_ml = calculate_lognormal_params(medium_large_median, medium_large_p90)
print(f"Medium+Large: mu = {mu_ml:.2f}, sigma = {sigma_ml:.2f}")