// Function to calculate mortgage affordability 
function calculateMortgage (income, deposit, propertyValue){
    //ensure the deposit is at least 10% of the property value
    if (deposit < propertyValue * 0.1) {
        return null; //shows the mortgage isnt possible without 10% deposit
    }

    const maxLoanAmount = income * 0.7; //only using 70% of the income
    const affordableLoan = maxLoanAmount + deposit;

    return affordableLoan.toFixed(2);
}

//function to handle form submission and display result

function calculate() {
    const deposit = parseFloat(document.getElementById('deposit').value);
    const income = parseFloat(document.getElementById('income').value);
    const propertyValue = parseFloat(document.getElementById('propertyValue').value);
    const affordableLoan = calculateMortgage(deposit, income, propertyValue);

    if (deposit && income && propertyValue) {
        
        if (affordableLoan !== null) {
            document.getElementById('result').textContent = `You can afford a mortgage of; ${affordableLoan}`; // remember to use backticks for some formulas
        } else {
            document.getElementById('result').textContent = `A 10% deposit is required for a mortgage`;
        }
        } else {
            document.getElementById('result').textContent = `Please fill in all fields`;
        }

    }

