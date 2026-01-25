FROM node:25-alpine

WORKDIR /app

COPY package.json .

RUN npm install

<<<<<<< HEAD
COPY consumer.js .

CMD ["npm", "start"]
=======
COPY consumer_dlq.js .

CMD ["node", "consumer_dlq.js"]
>>>>>>> a2a0bcf66fd1a0dd15548d64f96a20a658a38abc
