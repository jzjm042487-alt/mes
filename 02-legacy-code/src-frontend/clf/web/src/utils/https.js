import {Get,Post,Put,Patch,Delete} from "@/utils/request";

export default {
  get: (url,params) => {
    return Get(url,params);
  },
  post: (url,params) => {
    return Post(url,params);
  },
  put: (url,params) => {
    return Put(url,params);
  },
  delete: (url,params) => {
    return Delete(url,params);
  }
}
