
import { useEffect, useState } from 'react'
import {
  getEmployees,
  createEmployee,
  ApiException,
} from '../services/employeeService'
import EmployeeForm from '../components/employees/EmployeeForm'
import type { Employee, EmployeeRequest } from '../types/employee'
import type { ApiError } from '../types/api'

function Employees() {
  const [employees, setEmployees] = useState<Employee[]>([])
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState<string | null>(null)
  const [formErrors, setFormErrors] = useState<ApiError>({})

  useEffect(() => {
    async function loadEmployees() {
      try {
        const data = await getEmployees()
        setEmployees(data)
      } catch {
        setError('Unable to load employees')
      } finally {
        setLoading(false)
      }
    }

    loadEmployees()
  }, [])

  async function handleEmployeeCreated(employee: EmployeeRequest) {
    setError(null)
    setFormErrors({})

    try {
      const createdEmployee = await createEmployee(employee)

      setEmployees((previousEmployees) => [
        ...previousEmployees,
        createdEmployee,
      ])
    } catch (error) {
      if (error instanceof ApiException) {
        setFormErrors(error.errors)
      } else {
        setError('Unable to create employee')
      }

      throw error
    }
  }

  return (
    <div className="page-content">
      <h2>Employees</h2>

      <EmployeeForm
        onEmployeeCreated={handleEmployeeCreated}
        errors={formErrors}
      />

      {error && <p className="error-message">{error}</p>}

      {loading ? (
        <p>Loading employees...</p>
      ) : employees.length === 0 ? (
        <p>No employees found.</p>
      ) : (
        <table className="employee-table">
          <thead>
            <tr>
              <th>ID</th>
              <th>Name</th>
              <th>Email</th>
              <th>Department</th>
            </tr>
          </thead>
          <tbody>
            {employees.map((employee) => (
              <tr key={employee.id}>
                <td>{employee.id}</td>
                <td>{employee.name}</td>
                <td>{employee.email}</td>
                <td>{employee.department ?? '-'}</td>
              </tr>
            ))}
          </tbody>
        </table>
      )}
    </div>
  )
}

export default Employees
