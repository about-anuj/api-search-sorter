import React from 'react';
import './SearchBar.css';

const SearchBar = ({ onSearch, searchTerm, setSearchTerm }) => {
  const handleKeyPress = (e) => {
    if (e.key === 'Enter') {
      onSearch(searchTerm);
    }
  };

  return (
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
        <button className="search-button" onClick={() => onSearch(searchTerm)}>
          <i className="fas fa-search"></i>
        </button>
      </div>
    </div>
  );
};

export default SearchBar;