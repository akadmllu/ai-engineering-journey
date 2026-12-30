export interface Employee {
    id: number
    name: string
    email: string
    department: string | null
}

export interface EmployeeRequest {
    name: string
    email: string
    department: string | null
}