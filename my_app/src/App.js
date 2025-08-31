import { useEffect, useState } from "react";
import "./App.css";

function App() {
  const [searchTerm, setSearchTerm] = useState('');
  const [users, setUsers] = useState([]);
  const [filteredUsers, setFilteredUsers] = useState([]);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');
  const [sortAge, setSortAge] = useState('');
  const [filterRole, setFilterRole] = useState('');

  // Extract unique roles from users for the filter dropdown
  const uniqueRoles = [...new Set(users.map(user => user.role))].sort();

  // Apply filters and sorting
  useEffect(() => {
    let result = [...users];
    
    // Apply role filter
    if (filterRole) {
      result = result.filter(user => user.role === filterRole);
    }
    
    // Apply age sorting
    if (sortAge === 'asc') {
      result.sort((a, b) => a.age - b.age);
    } else if (sortAge === 'desc') {
      result.sort((a, b) => b.age - a.age);
    }
    
    setFilteredUsers(result);
  }, [users, sortAge, filterRole]);

  const handleSearch = async (term) => {
    if (term.length >= 3) {
      setLoading(true);
      setError('');
      
      try {
        // Make API call to your backend
        const response = await fetch(`http://localhost:8080/api/users/search?text=${term}`);
        
        if (!response.ok) {
          throw new Error(`HTTP error! status: ${response.status}`);
        }
        
        const data = await response.json();
        setUsers(data);
      } catch (err) {
        setError('Failed to fetch users. Please try again.');
      } finally {
        setLoading(false);
      }
    } else if (term.length === 0) {
      // Clear results if search term is empty
      setUsers([]);
    }
  };

  const handleKeyPress = (e) => {
    if (e.key === 'Enter') {
      handleSearch(searchTerm);
    }
  };

  return (
    <div className="App">
      <div className="container">
        <header>
          <div className="logo">UserSearch</div>
          <p>Find users by name or SSN</p>
        </header>
        
        <div className="search-container">
          <div className="search-box">
            <input 
              type="text" 
              className="search-input" 
              placeholder="Search by first name, last name, or SSN..." 
              value={searchTerm}
              onChange={(e) => setSearchTerm(e.target.value)}
              onKeyPress={handleKeyPress}
            />
            <button className="search-button" onClick={() => handleSearch(searchTerm)}>
              <i className="fas fa-search"></i>
            </button>
          </div>
        </div>
        
        {users.length > 0 && (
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
                {uniqueRoles.map(role => (
                  <option key={role} value={role}>{role}</option>
                ))}
              </select>
            </div>
          </div>
        )}
        
        <div className="results-info">
          Showing <span id="results-count">{filteredUsers.length}</span> results
          {filterRole && <span> for role: {filterRole}</span>}
        </div>
        
        {error && (
          <div className="error">
            <i className="fas fa-exclamation-circle"></i> {error}
          </div>
        )}
        
        {loading ? (
          <div className="loading">
            <i className="fas fa-spinner fa-spin"></i> Searching...
          </div>
        ) : filteredUsers.length > 0 ? (
          <div className="user-grid">
            {filteredUsers.map(user => (
              <div key={user.id} className="user-card">
                <div className="user-header">
                  <img src={user.image} alt={`${user.firstName} ${user.lastName}`} className="user-image" />
                  <div className="user-name">{user.firstName} {user.lastName}</div>
                  <div className="user-role">{user.role}</div>
                </div>
                
                <div className="user-details">
                  <div className="user-detail">
                    <span className="detail-label">Age:</span>
                    <span className="detail-value">{user.age}</span>
                  </div>
                  <div className="user-detail">
                    <span className="detail-label">SSN:</span>
                    <span className="detail-value">{user.ssn}</span>
                  </div>
                  <div className="user-detail">
                    <span className="detail-label">Gender:</span>
                    <span className="detail-value">{user.gender}</span>
                  </div>
                  <div className="user-detail">
                    <span className="detail-label">Email:</span>
                    <span className="detail-value">{user.email}</span>
                  </div>
                  <div className="user-detail">
                    <span className="detail-label">Phone:</span>
                    <span className="detail-value">{user.phone}</span>
                  </div>
                  <div className="user-detail">
                    <span className="detail-label">Address:</span>
                    <span className="detail-value">
                      {user.address.address}, {user.address.city}, {user.address.stateCode} {user.address.postalCode}
                    </span>
                  </div>
                  <div className="user-detail">
                    <span className="detail-label">Company:</span>
                    <span className="detail-value">{user.company.name} ({user.company.department})</span>
                  </div>
                  <div className="user-detail">
                    <span className="detail-label">Title:</span>
                    <span className="detail-value">{user.company.title}</span>
                  </div>
                </div>
              </div>
            ))}
          </div>
        ) : searchTerm.length >= 3 ? (
          <div className="no-results">
            <i className="fas fa-search fa-2x" style={{marginBottom: '15px'}}></i>
            <p>No users found matching your search</p>
          </div>
        ) : (
          <div className="no-results">
            <i className="fas fa-search fa-2x" style={{marginBottom: '15px'}}></i>
            <p>Enter at least 3 characters to search for users</p>
          </div>
        )}
        
        <footer>
          <p>Made by Anuj &copy; 2025 | React Frontend for User API</p>
        </footer>
      </div>
    </div>
  );
}

export default App;