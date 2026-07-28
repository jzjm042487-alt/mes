/**
 * 获取附件URL
 * @param attachmentId 附件ID
 * @param rootId       文件服务器根路径ID  mom-attachments
 * @returns 附件URL
 */
export const getAttachmentUrl = (attachmentId:string, rootId:string="default-root") => {
  let url = "https:" == document.location.protocol ? "https://" : "http://";
  url += window.location.host;
  url += `/api/runtime/dfs/v1.0/doc/filecontent?metadataid=${attachmentId}&rootid=${rootId}&token=${getToken(attachmentId, rootId)}`;
  return url;
};

const mergeString = (str:string, str1:string) => {
  let min = str.length < str1.length ? str.length : str1.length;
  let res = "";
  let i = 0;
  for (i = 0; i < min; i++) {
    res += str.substring(i, i + 1);
    res += str1.substring(i, i + 1);
  }
  res += str.length < str1.length ? str1.substring(i) : str.substring(i);
  return res;
};

const switchStr = (str1:string, str2:string, str3:string, i: number) => {
  switch (i) {
    case 1: return str1;
    case 2: return str2;
    case 3: return str3;
  }
};
/**
 * 获取附件token
 * @param attachmentId 附件ID
 * @param rootId       文件服务器根路径ID
 * @returns 资源token
 */
export const getToken = (attachmentId:string, rootId:string="default-root") => {
  let str = mergeString(attachmentId, rootId);
  let array = [1, 2, 3];
  if (str.length > 24) { str = str.substring(0, 24); }
  let length = Math.floor(str.length / 3);
  let str1 = str.substring(0, length);
  let str2 = str.substring(length, 2 * length);
  let str3 = str.substring(2 * length, 3 * length);
  let randomArray = [];
  var random = Math.ceil(Math.random() * 3);
  randomArray.push(array[random - 1]);
  array.splice(random - 1, 1);
  random = Math.ceil(Math.random() * 2);
  randomArray.push(array[random - 1]);
  array.splice(random - 1, 1);
  randomArray.push(array[0]);
  let timeStamp = Math.round(new Date().getTime() / 1000) + "";
  return timeStamp.substring(0, 5) + "times" + randomArray[0] + ""
    + randomArray[1] + "" + randomArray[2] + switchStr(str1, str2, str3, randomArray[0])
    + switchStr(str1, str2, str3, randomArray[1]) +
    switchStr(str1, str2, str3, randomArray[2]) + "times" + timeStamp.substring(5);
};
