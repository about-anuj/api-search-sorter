// Utility functions

export const formatSSN = (ssn) => {
  // Format SSN for display (e.g., 123456789 -> 123-45-6789)
  if (!ssn) return '';
  if (ssn.includes('-')) return ssn;
  
  return ssn.replace(/(\d{3})(\d{2})(\d{4})/, '$1-$2-$3');
};

export const debounce = (func, wait) => {
  let timeout;
  return function executedFunction(...args) {
    const later = () => {
      clearTimeout(timeout);
      func(...args);
    };
    clearTimeout(timeout);
    timeout = setTimeout(later, wait);
  };
};