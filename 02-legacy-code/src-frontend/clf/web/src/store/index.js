import Vue from 'vue'
import Vuex from 'vuex'
Vue.use(Vuex)
export default new Vuex.Store({
    state: {
        menu_data: []
    },
    mutations: {
            setMenuData(state, meun) {
                state.menu = meun
            },
    },
    getters: {
        getMenu(state) {
            return state.menu
        }
    }
})