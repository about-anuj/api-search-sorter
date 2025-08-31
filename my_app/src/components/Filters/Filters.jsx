import React from 'react';
import './Filters.css';

const Filters = ({ sortAge, setSortAge, filterRole, setFilterRole }) => {
  return (
    <div className="filters">
      <div className="filter-group">
        <span className="filter-label">Sort by Age:</span>
        <select 
          value={sortAge}
          onChange={(e) => setSortAge(e.target.value)}
        >
          <option value="">None</option>
          <option value="asc">Ascending</option>
          <option value="desc">Descending</option>
        </select>
      </div>
      
      <div className="filter-group">
        <span className="filter-label">Filter by Role:</span>
        <select 
          value={filterRole}
          onChange={(e) => setFilterRole(e.target.value)}
        >
          <option value="">All Roles</option>
          <option value="admin">Admin</option>
          <option value="user">User</option>
          <option value="manager">Manager</option>
          <option value="editor">Editor</option>
        </select>
      </div>
    </div>
  );
};

export default Filters;