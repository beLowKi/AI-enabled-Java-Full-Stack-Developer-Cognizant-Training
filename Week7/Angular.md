
Next to React, this is one of the big 2 frontend technologies. It's a component-based framework which means a web page is broken into many smaller components that can be reused anywhere. Unlike React, which is a UI library, Angular is a "complete application framework" that doesn't need any additional dependencies to build a full app; e.g., routing.

## Project Structure

- package.json
	- Contains project information and dependencies
- package-lock.json
	- Contains URL where each dependency is resolved
	- "npm install" generates it
- node_modules
	- Large folder the contains all downloaded dependencies
	- Not pushed to repository because "npm install" generates it
- public
	- All public assets
	- icons, images, and other assets
- angular.json
	- App-level config file used by Angular
- tsconfig.json
	- TypeScript config file
	- Controls transpilation of TS -> JS
- tsconfig.spec.json
	- TypeScript config file for test cases
- src (source)
	- index.html (main entry point for browser and main HTML file served)
	- styles.css (global CSS file)
	- main.ts (main TS entry point)
	- app
		- app.config.ts (configuration file)
		- app.routes.ts (route configuration)
		- Standard Component Files
			- app.spec.ts 
			- app.html
			- app.css
			- app.ts

## Component Structure

- \<name>.html (content)
- \<name>.css (styling)
- \<name>.spec.ts (test cases)
- \<name>.ts (business logic)

## Appendix

| Term      | Definition                                                                                                     |
| --------- | -------------------------------------------------------------------------------------------------------------- |
| Component | Pages are split into these. Each one is defined in Angular to increase readability and modularity of web apps. |
| Service   |                                                                                                                |
| Signal    |                                                                                                                |
