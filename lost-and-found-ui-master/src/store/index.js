import Vue from "vue";
import Vuex from "vuex";

Vue.use(Vuex)

export default new Vuex.Store({
  state:{
    teachId: '',
    teachName: '',
    classId: '',
    parentId: '',
    parentName: '',
    adminName: '',
  },
  mutations:{
    saveTeachId(state,teachId){
      state.teachId=teachId
    },
    saveTeachName(state,teachName){
      state.teachName=teachName
    },
    saveClassId(state,classId){
      state.classId=classId
    },
    saveParentId(state,parentId){
      state.parentId=parentId
    },
    saveParentName(state,parentName){
      state.parentName=parentName
    },
    saveAdminName(state,adminName){
      state.adminName=adminName
    }
  }

})
