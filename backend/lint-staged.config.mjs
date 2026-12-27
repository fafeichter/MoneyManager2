const checkstyleTasks = {
	main: ':backend:checkstyleMain',
	test: ':backend:checkstyleTest',
};

export default {
	'src/{main,test}/**/*.java': (files) => {
		const tasks = Object.entries(checkstyleTasks)
			.filter(([sourceSet]) => files.some((file) => file.includes(`/backend/src/${sourceSet}/`)))
			.map(([, task]) => task);

		return `../gradlew -p .. ${tasks.join(' ')}`;
	},
};