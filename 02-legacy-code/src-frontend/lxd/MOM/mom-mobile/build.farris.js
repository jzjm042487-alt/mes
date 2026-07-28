import fs from 'fs';
import path from 'path';
import { fileURLToPath } from 'url';

const __filename = fileURLToPath(import.meta.url);
const __dirname = path.dirname(__filename);

const filePath = path.resolve(__dirname, 'dist/index.html'); // 打包输出的文件位置

let htmlContent = fs.readFileSync(filePath, 'utf-8');

// 在生产环境下释放脚本标签
htmlContent = htmlContent.replace('<!--FARRIS', '');
htmlContent = htmlContent.replace('<!--FARRIS', '');
htmlContent = htmlContent.replace('FARRIS-->', '');
htmlContent = htmlContent.replace('FARRIS-->', '');

fs.writeFileSync(filePath, htmlContent, 'utf-8');
console.log('Farris build success!');