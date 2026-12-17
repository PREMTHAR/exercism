package twofer

func ShareWith(name string) string {
	var newName string;
	if (name == "") {
		newName = "you";
	} else {
		newName = name;
	}
	return "One for " + newName + ", one for me.";
}
