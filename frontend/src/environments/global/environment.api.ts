export const api = {
  // GET
  getAllTurnovers: '/api/v1/turnovers',
  getTurnoverYearSummary: '/api/v1/turnovers/year/summary',
  getTurnoverMonthSum: '/api/v1/turnovers/month/sum',
  getTurnoverYearSum: '/api/v1/turnovers/year/sum',
  getTurnoverTotalSum: '/api/v1/turnovers/sum',
  getAllYears: '/api/v1/turnovers/years',
  getAllMonthsOfYear: '/api/v1/turnovers/months',
  getAllTurnoversOfMonth: '/api/v1/turnovers/month',
  getAllTurnoversOfYear: '/api/v1/turnovers/year',
  getAllDescriptionFields: '/api/v1/descriptionFields',
  getAllImportExceptions: '/api/v1/importExceptions',
  getDateOfLastImport: '/api/v1/turnovers/dateOfLastImport',
  getYearStatistic: '/api/v1/turnovers/year/statistic',
  getUser: `/api/v1/users/`,

  // POST
  postImport: '/api/v1/import',
};
