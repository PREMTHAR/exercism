class Badge {
    public String print(Integer id, String name, String department) {
		String idLabel = (id != null) ? "[" + id + "] - " : "";
		String departmentLabel = (department != null) ? department.toUpperCase() : "OWNER";
		return idLabel + name + " - " + departmentLabel;
		//	String employeeBadgeLabel = null;
//	if (id != null && department != null) {
//	employeeBadgeLabel = "[" + id + "]" + " - " + name + " - " + department.toUpperCase();
//	return employeeBadgeLabel;
//	} else if (id == null && department != null) {
//	employeeBadgeLabel = name + " - " + department.toUpperCase();
//        return employeeBadgeLabel;
//	} else if (id != null && department == null) {
//        employeeBadgeLabel = "[" + id + "]" + " - " + name + " - " + "OWNER";
//        return employeeBadgeLabel;
//        } else if (id == null && department == null) {
//        employeeBadgeLabel = name + " - " + "OWNER";
//        return employeeBadgeLabel;
//        } else {
// 	return employeeBadgeLabel;
//	}
}
}
