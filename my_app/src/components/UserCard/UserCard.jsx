import React from 'react';
import './UserCard.css';

const UserCard = ({ user }) => {
  return (
    <div className="user-card">
      <div className="user-name">{user.firstName} {user.lastName}</div>
      <div className="user-detail">
        <span className="detail-label">Age:</span>
        <span className="detail-value">{user.age}</span>
      </div>
      <div className="user-detail">
        <span className="detail-label">SSN:</span>
        <span className="detail-value">{user.ssn}</span>
      </div>
      <div className="user-detail">
        <span className="detail-label">Role:</span>
        <span className="detail-value">{user.role}</span>
      </div>
    </div>
  );
};

export default UserCard;