
import { useState } from 'react'
import type { EmployeeRequest } from '../../types/employee'
import type { ApiError } from '../../types/api'

interface EmployeeFormProps {
    onEmployeeCreated: (employee: EmployeeRequest) => Promise<void>
    errors: ApiError
}

function EmployeeForm({
    onEmployeeCreated,
    errors,
}: EmployeeFormProps) {
    const [name, setName] = useState('')
    const [email, setEmail] = useState('')
    const [department, setDepartment] = useState('')
    const [submitting, setSubmitting] = useState(false)

    async function handleSubmit(event: React.FormEvent<HTMLFormElement>) {
        event.preventDefault()

        if (submitting) return

        const employee: EmployeeRequest = {
            name,
            email,
            department: department || null,
        }

        try {
            setSubmitting(true)

            await onEmployeeCreated(employee)

            setName('')
            setEmail('')
            setDepartment('')
        } catch {
            // Keep entered values when employee creation fails
        } finally {
            setSubmitting(false)
        }
    }

    return (
        <form className="employee-form" onSubmit={handleSubmit}>
            <h3>Create Employee</h3>

            <div className="form-group">
                <label htmlFor="name">Name</label>
                <input
                    id="name"
                    type="text"
                    value={name}
                    onChange={(event) => setName(event.target.value)}
                    className={errors.name ? 'input-error' : ''}
                />
                {errors.name && (
                    <p className="field-error">{errors.name}</p>
                )}
            </div>

            <div className="form-group">
                <label htmlFor="email">Email</label>
                <input
                    id="email"
                    type="email"
                    value={email}
                    onChange={(event) => setEmail(event.target.value)}
                    className={errors.email ? 'input-error' : ''}
                />
                {errors.email && (
                    <p className="field-error">{errors.email}</p>
                )}
            </div>

            <div className="form-group">
                <label htmlFor="department">Department</label>
                <input
                    id="department"
                    type="text"
                    value={department}
                    onChange={(event) => setDepartment(event.target.value)}
                    className={errors.department ? 'input-error' : ''}
                />
                {errors.department && (
                    <p className="field-error">{errors.department}</p>
                )}
            </div>

            {errors.message && (
                <p className="error-message">{errors.message}</p>
            )}

            <button type="submit" disabled={submitting}>
                {submitting ? 'Creating...' : 'Create Employee'}
            </button>
        </form>
    )
}

export default EmployeeForm
