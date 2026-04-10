/**
 * Personal Finance Smart Advisor — Frontend Logic
 * Communicates with Spring Boot REST APIs on port 8081.
 */

const API_BASE = 'http://localhost:8081/api';

// ===== Navigation =====

function showPage(pageId) {
    // Hide all sections
    document.querySelectorAll('.page-section').forEach(s => s.classList.remove('active'));
    document.querySelectorAll('.nav-item').forEach(n => n.classList.remove('active'));

    // Activate target
    document.getElementById('page-' + pageId).classList.add('active');
    document.getElementById('nav-' + pageId).classList.add('active');

    // Refresh data when navigating
    if (pageId === 'dashboard')     loadDashboard();
    if (pageId === 'transactions')  loadTransactions();
    if (pageId === 'budget')        loadBudgets();
}

// ===== Toast Notifications =====

function showToast(message, type = 'success') {
    const container = document.getElementById('toast-container');
    const toast = document.createElement('div');
    toast.className = 'toast ' + type;
    toast.textContent = message;
    container.appendChild(toast);
    setTimeout(() => toast.remove(), 3000);
}

// ===== Utility =====

function formatCurrency(val) {
    return '₹' + Number(val || 0).toLocaleString('en-IN', { minimumFractionDigits: 2, maximumFractionDigits: 2 });
}

// ===== Add Transaction =====

async function handleAddTransaction(e) {
    e.preventDefault();
    const dto = {
        description: document.getElementById('txn-desc').value,
        amount: parseFloat(document.getElementById('txn-amount').value),
        type: document.getElementById('txn-type').value,
        category: document.getElementById('txn-category').value,
        date: document.getElementById('txn-date').value
    };

    try {
        const res = await fetch(API_BASE + '/transactions', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(dto)
        });
        if (!res.ok) throw new Error('Failed to add transaction');
        showToast('Transaction added successfully!');
        document.getElementById('transaction-form').reset();
        // Reset date to today
        document.getElementById('txn-date').value = new Date().toISOString().split('T')[0];
    } catch (err) {
        showToast(err.message, 'error');
    }
}

// ===== Load All Transactions =====

async function loadTransactions() {
    try {
        const res = await fetch(API_BASE + '/transactions');
        const data = await res.json();
        const container = document.getElementById('transactions-table');

        if (!data || data.length === 0) {
            container.innerHTML = `
                <div class="empty-state">
                    <div class="empty-icon">📋</div>
                    <p>No transactions found.</p>
                </div>`;
            return;
        }

        // Sort by date descending
        data.sort((a, b) => new Date(b.date) - new Date(a.date));

        let html = `<div class="table-container"><table>
            <thead><tr>
                <th>Date</th><th>Description</th><th>Category</th><th>Type</th><th>Amount</th>
            </tr></thead><tbody>`;

        data.forEach(t => {
            const badgeClass = t.type === 'INCOME' ? 'income' : 'expense';
            html += `<tr>
                <td>${t.date}</td>
                <td>${t.description}</td>
                <td>${t.category}</td>
                <td><span class="badge ${badgeClass}">${t.type}</span></td>
                <td style="font-weight:600; color: ${t.type === 'INCOME' ? 'var(--success)' : 'var(--danger)'}">
                    ${t.type === 'INCOME' ? '+' : '-'}${formatCurrency(t.amount)}
                </td>
            </tr>`;
        });
        html += '</tbody></table></div>';
        container.innerHTML = html;
    } catch (err) {
        showToast('Failed to load transactions', 'error');
    }
}

// ===== Set Budget =====

async function handleSetBudget(e) {
    e.preventDefault();
    const dto = {
        month: parseInt(document.getElementById('budget-month').value),
        year: parseInt(document.getElementById('budget-year').value),
        budgetLimit: parseFloat(document.getElementById('budget-limit').value)
    };

    try {
        const res = await fetch(API_BASE + '/budgets', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(dto)
        });
        if (!res.ok) throw new Error('Failed to set budget');
        showToast('Budget set successfully!');
        loadBudgets();
    } catch (err) {
        showToast(err.message, 'error');
    }
}

// ===== Load All Budgets =====

async function loadBudgets() {
    try {
        const res = await fetch(API_BASE + '/budgets');
        const data = await res.json();
        const container = document.getElementById('budgets-table');

        if (!data || data.length === 0) {
            container.innerHTML = `
                <div class="empty-state">
                    <div class="empty-icon">🎯</div>
                    <p>No budgets set yet.</p>
                </div>`;
            return;
        }

        const months = ['', 'Jan', 'Feb', 'Mar', 'Apr', 'May', 'Jun',
                         'Jul', 'Aug', 'Sep', 'Oct', 'Nov', 'Dec'];

        let html = `<div class="table-container"><table>
            <thead><tr>
                <th>Month</th><th>Budget Limit</th><th>Current Spending</th><th>Status</th>
            </tr></thead><tbody>`;

        data.forEach(b => {
            let status = '✅ On Track';
            let statusColor = 'var(--success)';
            if (b.currentSpending > b.budgetLimit) {
                status = '🚨 Exceeded';
                statusColor = 'var(--danger)';
            } else if (b.currentSpending >= b.budgetLimit * 0.8) {
                status = '⚠️ Warning';
                statusColor = 'var(--warning)';
            }
            html += `<tr>
                <td>${months[b.month]} ${b.year}</td>
                <td>${formatCurrency(b.budgetLimit)}</td>
                <td>${formatCurrency(b.currentSpending)}</td>
                <td style="font-weight:600; color:${statusColor}">${status}</td>
            </tr>`;
        });
        html += '</tbody></table></div>';
        container.innerHTML = html;
    } catch (err) {
        showToast('Failed to load budgets', 'error');
    }
}

// ===== Generate Report =====

async function handleGenerateReport(e) {
    e.preventDefault();
    const month = parseInt(document.getElementById('report-month').value);
    const year = parseInt(document.getElementById('report-year').value);

    try {
        const res = await fetch(API_BASE + '/reports/monthly?month=' + month + '&year=' + year);
        const report = await res.json();

        document.getElementById('report-stats').innerHTML = `
            <div class="report-stat">
                <div class="label">Total Income</div>
                <div class="value income">${formatCurrency(report.totalIncome)}</div>
            </div>
            <div class="report-stat">
                <div class="label">Total Expense</div>
                <div class="value expense">${formatCurrency(report.totalExpense)}</div>
            </div>
            <div class="report-stat">
                <div class="label">Net Savings</div>
                <div class="value savings">${formatCurrency(report.savings)}</div>
            </div>`;

        document.getElementById('report-summary').textContent = report.summary;
        document.getElementById('report-result').style.display = 'block';
        showToast('Report generated!');
    } catch (err) {
        showToast('Failed to generate report', 'error');
    }
}

// ===== Dashboard =====

async function loadDashboard() {
    const now = new Date();
    const month = now.getMonth() + 1;
    const year = now.getFullYear();

    try {
        // Load report for current month
        const reportRes = await fetch(API_BASE + '/reports/monthly?month=' + month + '&year=' + year);
        const report = await reportRes.json();

        document.getElementById('dash-income').textContent = formatCurrency(report.totalIncome);
        document.getElementById('dash-expense').textContent = formatCurrency(report.totalExpense);
        document.getElementById('dash-savings').textContent = formatCurrency(report.savings);

        // Load budget
        try {
            const budgetRes = await fetch(API_BASE + '/budgets/month?month=' + month + '&year=' + year);
            if (budgetRes.ok) {
                const budget = await budgetRes.json();
                document.getElementById('dash-budget').textContent = formatCurrency(budget.budgetLimit);
            } else {
                document.getElementById('dash-budget').textContent = 'Not Set';
            }
        } catch {
            document.getElementById('dash-budget').textContent = 'Not Set';
        }

        // Load alerts
        const alertRes = await fetch(API_BASE + '/budgets/alerts');
        const alerts = await alertRes.json();
        const alertContainer = document.getElementById('dashboard-alerts');

        if (alerts && alerts.length > 0) {
            // Show last 5
            const recent = alerts.slice(-5).reverse();
            alertContainer.innerHTML = recent.map(a => `
                <div class="alert-item ${a.severity}">
                    <span class="alert-icon">${a.severity === 'CRITICAL' ? '🚨' : '⚠️'}</span>
                    <div class="alert-body">
                        <div class="alert-msg">${a.message}</div>
                        <div class="alert-time">${new Date(a.timestamp).toLocaleString()}</div>
                    </div>
                    <span class="badge ${a.severity.toLowerCase()}">${a.severity}</span>
                </div>`).join('');
        } else {
            alertContainer.innerHTML = `
                <div class="empty-state">
                    <div class="empty-icon">🔔</div>
                    <p>No alerts yet. Set a budget to get started!</p>
                </div>`;
        }

        // Load recent transactions
        const txnRes = await fetch(API_BASE + '/transactions');
        const txns = await txnRes.json();
        const txnContainer = document.getElementById('dashboard-recent-txns');

        if (txns && txns.length > 0) {
            const recent = txns.sort((a, b) => new Date(b.date) - new Date(a.date)).slice(0, 5);
            let html = `<div class="table-container"><table>
                <thead><tr>
                    <th>Date</th><th>Description</th><th>Type</th><th>Amount</th>
                </tr></thead><tbody>`;
            recent.forEach(t => {
                const badgeClass = t.type === 'INCOME' ? 'income' : 'expense';
                html += `<tr>
                    <td>${t.date}</td>
                    <td>${t.description}</td>
                    <td><span class="badge ${badgeClass}">${t.type}</span></td>
                    <td style="font-weight:600; color: ${t.type === 'INCOME' ? 'var(--success)' : 'var(--danger)'}">
                        ${t.type === 'INCOME' ? '+' : '-'}${formatCurrency(t.amount)}
                    </td>
                </tr>`;
            });
            html += '</tbody></table></div>';
            txnContainer.innerHTML = html;
        } else {
            txnContainer.innerHTML = `
                <div class="empty-state">
                    <div class="empty-icon">📝</div>
                    <p>No transactions recorded yet.</p>
                </div>`;
        }

    } catch (err) {
        console.error('Dashboard load error:', err);
    }
}

// ===== Initialize =====

document.addEventListener('DOMContentLoaded', () => {
    // Set default date to today
    const today = new Date().toISOString().split('T')[0];
    document.getElementById('txn-date').value = today;

    // Set default month & year in selects
    const now = new Date();
    document.getElementById('budget-month').value = now.getMonth() + 1;
    document.getElementById('report-month').value = now.getMonth() + 1;

    // Load dashboard
    loadDashboard();
});
