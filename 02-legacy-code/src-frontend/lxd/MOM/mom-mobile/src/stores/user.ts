import { defineStore } from 'pinia';
import { getInfo, getUserTeam, getUserFactory } from '@/api';
import cache from '@/utils/cache';

interface UserSetting {
  imgblob: string;
}

interface ThemeInfo {
  path: {
    themesColor: string;
  };
}

interface UserInfo {
  name: string;
  id: string;
  orgName: string;
  orgId: string;
  code: string;
  userSetting: UserSetting;
  themeInfo: ThemeInfo[];
}

interface TeamInfo {
  momteamname: string;
}

interface FactoryInfo {
  momFactoryAddress: string;
  momFactoryCode: string;
  momFactoryName: string;
  momFactoryShortName: string;
}

export const useUserStore = defineStore('user', {
  state: () => ({
    userInfo: {
      name: '',
      id: '',
      orgName: '',
      orgId: '',
      code: '',
      userSetting: {
        imgblob: '',
      },
      themeInfo: [{
        path: {
          themesColor: '',
        },
      }],
    } as UserInfo,
    teamList: [] as TeamInfo[],
    factoryList: [] as FactoryInfo[],
    isLoaded: false,
    _loadPromise: null as Promise<void> | null,
  }),

  getters: {
    hasUserInfo: (state) => !!state.userInfo.id,
    getUserId: (state) => state.userInfo.id,
    getUserName: (state) => state.userInfo.name,
    groupName: (state) => state.teamList.map(t => t.momteamname).join(',') || '暂无',
  },

  actions: {
    async loadUserInfo() {
      if (this._loadPromise) {
        return this._loadPromise;
      }
      if (this.isLoaded && this.userInfo.id) {
        return;
      }

      this._loadPromise = this._doLoadUserInfo();
      return this._loadPromise;
    },

    async _doLoadUserInfo() {
      try {
        const res = await getInfo();
        if (res.userInfo) {
          Object.assign(this.userInfo, res.userInfo);
          this.userInfo.themeInfo = res.themeInfo;

          if (cache.local.get('igix_theme_key')) {
            cache.local.set('igix_theme_key', this.userInfo.themeInfo[0]?.path?.themesColor || '');
          }

          const teamRes = await getUserTeam(this.userInfo.id);
          if (teamRes.result && teamRes.result.length > 0) {
            this.teamList = teamRes.result;
          } else {
            this.teamList = [];
          }

          const factoryRes = await getUserFactory();
          if (factoryRes.data && factoryRes.data.length > 0) {
            this.factoryList = factoryRes.data.map((item: any) => ({
              momFactoryAddress: item.momFactoryAddress,
              momFactoryCode: item.momFactoryCode,
              momFactoryName: item.momFactoryName,
              momFactoryShortName: item.momFactoryShortName,
            }));
          } else {
            this.factoryList = [];
          }

          this.isLoaded = true;
        }
      } catch (error) {
        console.error('加载用户信息失败:', error);
        throw error;
      } finally {
        this._loadPromise = null;
      }
    },

    resetUserInfo() {
      this.userInfo = {
        name: '',
        id: '',
        orgName: '',
        orgId: '',
        code: '',
        userSetting: {
          imgblob: '',
        },
        themeInfo: [{
          path: {
            themesColor: '',
          },
        }],
      };
      this.teamList = [];
      this.factoryList = [];
      this.isLoaded = false;
    },
  },
});
