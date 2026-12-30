import type { Employee, EmployeeRequest } from '../types/employee'
import type { ApiError } from '../types/api'

const API_BASE_URL = 'http://localhost:8080/employees'

export class ApiException extends Error {
    public errors: ApiError

    constructor(errors: ApiError) {
        super('API request failed')

        this.name = 'ApiException'
        this.errors = errors
    }
}

async function handleApiError(response: Response): Promise<never> {
    let errorData: ApiError

    try {
        errorData = await response.json()
    } catch {
        errorData = {
            message: 'Something went wrong',
        }
    }

    throw new ApiException(errorData)
}

export async function getEmployees(): Promise<Employee[]> {
    const response = await fetch(API_BASE_URL)

    if (!response.ok) {
        await handleApiError(response)
    }

    return response.json() as Promise<Employee[]>
}

export async function createEmployee(
    employee: EmployeeRequest
): Promise<Employee> {
    const response = await fetch(API_BASE_URL, {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json',
        },
        body: JSON.stringify(employee),
    })

    if (!response.ok) {
        await handleApiError(response)
    }

    return response.json() as Promise<Employee>
}