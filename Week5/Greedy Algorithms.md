
Builds a solution step by step, always taking the option that looks best right now. It never goes back on a choice: fast and simple, but not always optimal.

## Examples

### Coin Change problem

**Problem**: make $93 with the fewest bills
**Denominations** $1, $2, $5, $10, $20, $50, $100
**Greedy rule**: always selects the largest denomination that does not exceed the remaining amount

$50 => $20 => $20 => $2 => $1