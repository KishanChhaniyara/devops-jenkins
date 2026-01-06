pipeline{
    agent any

    parameters{
        choice(name: 'ENVIRONMENT', choices: ['prod-eu', 'prod-na', 'prod-apac'], description: 'Select the deployment environment')
        booleanParam(name: 'RUN_TESTS', defaultValue: true, description: 'Run tests before building the project')
    }
    
    tools{
         'nodejs-22-6-0', 'nodejs'

    }

    environment{
        MONGO_URI = 'mongodb+srv://supercluster.d83jj.mongodb.net/superData'
        MONGO_USERNAME = credentials('mongo-db-username')
        MONGO_PASSWORD = credentials('mongo-db-password')
        GITEA_TOKEN = credentials('gitea-api-token')
    }

    stages{
        stage('Install Dependencies'){
            steps{
                sh 'npm install' 
            }
        }
        
        stage('Run Tests'){
            when{
                expression { return params.RUN_TESTS }
            }
            steps{
                sh 'npm test'
            }
        }

        stage('Build Project'){
            steps{
                sh 'npm run build'
            }
        }
           
    }
}