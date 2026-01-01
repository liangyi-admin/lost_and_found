import axios from "axios";
import router from "../router"

axios.interceptors.request.use(
  config=>{
    const token=sessionStorage.getItem("token");
    if(token){
      config.headers['token']=token;
    }
    return config;
  },
  error => {
    console.log(error)
  }
)

axios.interceptors.response.use(
  response=>{
    console.log(response.data.code)
    if(response.data.code === -4){
      return router.push({
        path: '/'
      })
    }
    return response;
  },
  error => {
    console.log(error)
  }
)

export default axios
