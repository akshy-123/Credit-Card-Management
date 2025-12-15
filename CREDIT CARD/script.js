document.getElementById('applicationForm').addEventListener('submit', function(e) {
    e.preventDefault();
    
    // Collect form data
    const applicationData = {
        customerName: document.getElementById('customerName').value,
        email: document.getElementById('email').value,
        salary: parseFloat(document.getElementById('salary').value),
        age: parseInt(document.getElementById('age').value),
        creditScore: parseInt(document.getElementById('creditScore').value),
        employment: document.getElementById('employment').value
    };
    
    // Process application (simulating backend call)
    processApplication(applicationData);
});

function processApplication(data) {
    // This simulates the Java backend logic
    const decision = evaluateCreditCardApplication(data);
    
    displayResult(decision, data);
}

function evaluateCreditCardApplication(data) {
    // Credit card approval logic (mirrors Java logic)
    let approved = true;
    let reasons = [];
    let creditLimit = 0;
    
    // Condition 1: Minimum salary requirement
    if (data.salary < 25000) {
        approved = false;
        reasons.push("Annual salary must be at least $25,000");
    }
    
    // Condition 2: Age requirement
    if (data.age < 18) {
        approved = false;
        reasons.push("Applicant must be at least 18 years old");
    }
    
    // Condition 3: Credit score requirement
    if (data.creditScore < 600) {
        approved = false;
        reasons.push("Credit score must be at least 600");
    }
    
    // Condition 4: Employment status
    if (data.employment === 'unemployed') {
        approved = false;
        reasons.push("Valid employment status required");
    }
    
    // Calculate credit limit based on salary and credit score
    if (approved) {
        if (data.creditScore >= 750 && data.salary >= 75000) {
            creditLimit = 15000;
        } else if (data.creditScore >= 700 && data.salary >= 50000) {
            creditLimit = 10000;
        } else if (data.creditScore >= 650 && data.salary >= 35000) {
            creditLimit = 5000;
        } else {
            creditLimit = 2500;
        }
    }
    
    return {
        approved: approved,
        reasons: reasons,
        creditLimit: creditLimit,
        applicantName: data.customerName
    };
}

function displayResult(decision, applicantData) {
    const resultSection = document.getElementById('resultSection');
    const resultHeader = document.getElementById('resultHeader');
    const resultTitle = document.getElementById('resultTitle');
    const resultMessage = document.getElementById('resultMessage');
    const cardDetailsSection = document.getElementById('cardDetailsSection');
    
    // Show result section
    resultSection.style.display = 'block';
    resultSection.scrollIntoView({ behavior: 'smooth' });
    
    if (decision.approved) {
        // Approval case
        resultSection.className = 'card shadow-lg mb-4 approved';
        resultHeader.className = 'card-header bg-success text-white';
        resultTitle.textContent = '✅ Application Approved!';
        resultMessage.textContent = `Congratulations ${decision.applicantName}! Your credit card application has been approved.`;
        
        // Generate and display card details
        const cardDetails = generateCardDetails(applicantData, decision.creditLimit);
        displayCardDetails(cardDetails);
        cardDetailsSection.style.display = 'block';
        
    } else {
        // Denial case
        resultSection.className = 'card shadow-lg mb-4 denied';
        resultHeader.className = 'card-header bg-danger text-white';
        resultTitle.textContent = '❌ Application Denied';
        resultMessage.innerHTML = `We regret to inform you that your credit card application has been denied for the following reason(s):<br><br><ul>${decision.reasons.map(r => `<li>${r}</li>`).join('')}</ul>`;
        cardDetailsSection.style.display = 'none';
    }
}

function generateCardDetails(applicantData, creditLimit) {
    // Generate card number (random for demo)
    const cardNumber = '4' + Math.floor(Math.random() * 1000000000000000).toString().padStart(15, '0');
    const formattedCardNumber = cardNumber.match(/.{1,4}/g).join(' ');
    
    // Generate expiry date (3 years from now)
    const expiryDate = new Date();
    expiryDate.setFullYear(expiryDate.getFullYear() + 3);
    const expiryMonth = (expiryDate.getMonth() + 1).toString().padStart(2, '0');
    const expiryYear = expiryDate.getFullYear().toString().slice(-2);
    
    // Generate CVV
    const cvv = Math.floor(Math.random() * 900 + 100).toString();
    
    return {
        cardNumber: formattedCardNumber,
        cardHolder: applicantData.customerName.toUpperCase(),
        expiryDate: `${expiryMonth}/${expiryYear}`,
        cvv: cvv,
        creditLimit: `$${creditLimit.toLocaleString()}`
    };
}

function displayCardDetails(cardDetails) {
    document.getElementById('cardNumber').textContent = cardDetails.cardNumber;
    document.getElementById('cardHolder').textContent = cardDetails.cardHolder;
    document.getElementById('expiryDate').textContent = cardDetails.expiryDate;
    document.getElementById('cvv').textContent = cardDetails.cvv;
    document.getElementById('creditLimit').textContent = cardDetails.creditLimit;
}

function showServices() {
    const servicesModal = new bootstrap.Modal(document.getElementById('servicesModal'));
    servicesModal.show();
}