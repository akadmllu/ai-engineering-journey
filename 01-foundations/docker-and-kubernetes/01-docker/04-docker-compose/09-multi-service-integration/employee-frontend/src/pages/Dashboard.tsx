
import { useEffect, useState } from 'react'
import { getEmployees } from '../services/employeeService'

function Dashboard() {
  const [totalEmployees, setTotalEmployees] = useState(0)
  const [loading, setLoading] = useState(true)

  useEffect(() => {
    async function loadDashboardData() {
      try {
        const employees = await getEmployees()
        setTotalEmployees(employees.length)
      } catch (error) {
        console.error('Unable to load dashboard data', error)
      } finally {
        setLoading(false)
      }
    }

    loadDashboardData()
  }, [])

  return (
    <div className="dashboard-content">
      <div className="dashboard-heading">
        <h1>Dashboard</h1>
        <p>Welcome to Workforce Management.</p>
      </div>

      <div className="dashboard-cards">
        <div className="dashboard-card">
          <h3>Total Employees</h3>
          <p>{loading ? '...' : totalEmployees}</p>
        </div>

        <div className="dashboard-card">
          <h3>Departments</h3>
          <p>0</p>
        </div>

        <div className="dashboard-card">
          <h3>Active Projects</h3>
          <p>0</p>
        </div>
      </div>
    </div>
  )
}

export default Dashboard
