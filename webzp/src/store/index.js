import Vue from 'vue';
import Vuex from 'vuex';

Vue.use(Vuex);

const now = new Date();

const store = new Vuex.Store({
  state: {
    //定义显示或隐藏组件的全局变量
    show:'',
    username:'',
    status:'',
    // 存储token
    Authorization: localStorage.getItem('Authorization') ? localStorage.getItem('Authorization') : '',
    sessions:[{
     id:1,
      user:{
        name:'在线交流',
        img:require('../assets/image/1.jpg'),
      },
      messages:[{
        content:'Hello，欢迎来到社交招聘的聊天界面',
        date:now
      },{
        content:'在这里，你可以和企业进行交流',
        date:now
      },{
        content:'企业用户也可以和求职者进行交流',
        date:now
      }]
    }],
    currentSessionId:1,
    filterKey:''
  },
  mutations: {
    // 修改token，并将token存入localStorage
    changeLogin (state, user) {
      state.Authorization = user.Authorization;
      localStorage.setItem('Authorization', user.Authorization);
    },

    setJoinRoom(state,payload){
      state.joinRoom.push(payload)
    },
    setLeaveRoom(state,payload){
      state.leaveRoom.username = payload.username
    },changeCurrentSessionId (state,id) {
      state.currentSessionId = id;
    },
    addMessage (state,msg) {
      state.sessions[state.currentSessionId-1].messages.push({
        content:msg,
        date: new Date(),
        self:true
      })
    },
    INIT_DATA (state) {
      let data = localStorage.getItem('vue-chat-session');
      //console.log(data)
      if (data) {
        state.sessions = JSON.parse(data);
      }
    }

  },
  actions: {
    initData (context) {
      context.commit('INIT_DATA')
    }
  },
  modules: {
  }
});

store.watch(function (state) {
  return state.sessions
},function (val) {
  console.log('CHANGE: ', val);
  localStorage.setItem('vue-chat-session', JSON.stringify(val));
},{
  deep:true/*这个貌似是开启watch监测的判断,官方说明也比较模糊*/
})

export default store;
