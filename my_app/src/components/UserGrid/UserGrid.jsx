import React from 'react';
import UserCard from '../UserCard';
import './UserGrid.css';

const UserGrid = ({ users, loading, searchTerm }) => {
  if (loading) {
    return (
      <div className="loading">
        <i className="fas fa-spinner fa-spin"></i> Searching...
      </div>
    );
  }

  if (users.length > 0) {
    return (
      <div className="user-grid">
        {users.map(user => (
          <UserCard key={user.id} user={user} />
        ))}
      </div>
    );
  }

  if (searchTerm.length >= 3) {
    return (
      <div className="no-results">
        <i className="fas fa-search fa-2x" style={{marginBottom: '15px'}}></i>
        <p>No users found matching your search</p>
      </div>
    );
  }

  return (
    <div className="no-results">
      <i className="fas fa-search fa-2x" style={{marginBottom: '15px'}}></i>
      <p>Enter at least 3 characters to search for users</p>
    </div>
  );
};

export default UserGrid;