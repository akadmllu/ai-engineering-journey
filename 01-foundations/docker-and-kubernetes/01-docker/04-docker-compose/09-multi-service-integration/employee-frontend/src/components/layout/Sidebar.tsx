import { NavLink } from 'react-router-dom'

function Sidebar() {
  return (
    <aside className="sidebar">
      <div className="sidebar-brand">
        Workforce
      </div>

      <nav>
        <NavLink to="/dashboard">
          Dashboard
        </NavLink>

        <NavLink to="/employees">
          Employees
        </NavLink>

        <NavLink to="/departments">
          Departments
        </NavLink>

        <NavLink to="/projects">
          Projects
        </NavLink>
      </nav>
    </aside>
  )
}

export default Sidebar