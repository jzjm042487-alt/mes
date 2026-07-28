
import { Pipe, PipeTransform, Injectable } from '@angular/core';
import { TranslateService } from '@ngx-translate/core';
import { TranslateHttpLoader } from '@ngx-translate/http-loader';
import { Resolve, ActivatedRouteSnapshot, RouterStateSnapshot } from '@angular/router';
import { Observable, of } from 'rxjs';
import { catchError, switchMap } from "rxjs/operators";
import { HttpClient } from '@angular/common/http';
import { DomSanitizer} from '@angular/platform-browser';
import { BasePathService } from '@farris/rtf';
export function createTranslateLoader(http: HttpClient,version:string) {
  let versionSuffix = "";
  if (version) {
    versionSuffix = "?v=" + version;
  }
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglfgmljejkljcrk-front/dgmomglwjljejkljykmx/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"QueryScheme/query-scheme-1/ba2c8146-9d79-4199-b15e-a53369d59397":"移库数量","QueryScheme/query-scheme-1/ba2c8146-9d79-4199-b15e-a53369d59397/placeHolder":"","root-component":"","root-layout":"","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/filterText":"筛选","QueryScheme/query-scheme-1/113ff365-88f5-4e2b-86ee-b62323a0de6d":"主键","QueryScheme/query-scheme-1/113ff365-88f5-4e2b-86ee-b62323a0de6d/placeHolder":"","QueryScheme/query-scheme-1/022fcab7-1948-42a9-867a-fb6d000b3def":"版本","QueryScheme/query-scheme-1/022fcab7-1948-42a9-867a-fb6d000b3def/placeHolder":"","QueryScheme/query-scheme-1/76b780bf-79c4-4fac-a03e-bb0e72d52cc0":"任务编号","QueryScheme/query-scheme-1/76b780bf-79c4-4fac-a03e-bb0e72d52cc0/placeHolder":"","QueryScheme/query-scheme-1/35de9fa4-3420-439d-bfb4-290dc71080a0":"入库仓库id","QueryScheme/query-scheme-1/35de9fa4-3420-439d-bfb4-290dc71080a0/placeHolder":"","QueryScheme/query-scheme-1/dba6f8c2-cbdf-4f68-815f-dafbf9f6614a":"主键","QueryScheme/query-scheme-1/dba6f8c2-cbdf-4f68-815f-dafbf9f6614a/placeHolder":"","QueryScheme/query-scheme-1/e0252b04-9203-417e-8243-a0c2505479e5":"仓库名称","QueryScheme/query-scheme-1/e0252b04-9203-417e-8243-a0c2505479e5/placeHolder":"","QueryScheme/query-scheme-1/2b6f8cd4-c3a2-4f5b-b276-4c798ea0b7cf":"仓库编码","QueryScheme/query-scheme-1/2b6f8cd4-c3a2-4f5b-b276-4c798ea0b7cf/placeHolder":"","QueryScheme/query-scheme-1/437125c6-729c-46e7-9766-b303b8ad7aab":"生产计划id","QueryScheme/query-scheme-1/437125c6-729c-46e7-9766-b303b8ad7aab/placeHolder":"","QueryScheme/query-scheme-1/ff0636bd-87c9-43dd-9794-45f7e82cdd06":"主键","QueryScheme/query-scheme-1/ff0636bd-87c9-43dd-9794-45f7e82cdd06/placeHolder":"","QueryScheme/query-scheme-1/9e6bd70e-fa12-40c4-a0e0-19659843dd5b":"工号","QueryScheme/query-scheme-1/9e6bd70e-fa12-40c4-a0e0-19659843dd5b/placeHolder":"","QueryScheme/query-scheme-1/517829cb-2a03-4c1e-b9f9-46a366c6511a":"部件图号","QueryScheme/query-scheme-1/517829cb-2a03-4c1e-b9f9-46a366c6511a/placeHolder":"","QueryScheme/query-scheme-1/fae0a322-4565-47f1-9816-856ad84c464e":"部件名称","QueryScheme/query-scheme-1/fae0a322-4565-47f1-9816-856ad84c464e/placeHolder":"","QueryScheme/query-scheme-1/7f9332da-b9aa-4645-955b-c39777302ed9":"零件清单id","QueryScheme/query-scheme-1/7f9332da-b9aa-4645-955b-c39777302ed9/placeHolder":"","QueryScheme/query-scheme-1/b17c4b42-dfce-4cf4-a4d7-94a5edb2cf86":"主键","QueryScheme/query-scheme-1/b17c4b42-dfce-4cf4-a4d7-94a5edb2cf86/placeHolder":"","QueryScheme/query-scheme-1/88ccb60c-b51b-4ca0-a90b-9347b4d66c63":"图号(零件图)","QueryScheme/query-scheme-1/88ccb60c-b51b-4ca0-a90b-9347b4d66c63/placeHolder":"","QueryScheme/query-scheme-1/fe8b1727-102e-410a-b7c4-1fd6de72aafb":"零件编码","QueryScheme/query-scheme-1/fe8b1727-102e-410a-b7c4-1fd6de72aafb/placeHolder":"","QueryScheme/query-scheme-1/a3f5de54-8ca4-47b7-ba7e-bb54b5a18a31":"零件名称","QueryScheme/query-scheme-1/a3f5de54-8ca4-47b7-ba7e-bb54b5a18a31/placeHolder":"","QueryScheme/query-scheme-1/86ae2e68-98d8-4abf-8340-63238fadcd11":"数量","QueryScheme/query-scheme-1/86ae2e68-98d8-4abf-8340-63238fadcd11/placeHolder":"","QueryScheme/query-scheme-1/6fbfef97-e918-498f-ada3-7cd5bd3b4abb":"材料","QueryScheme/query-scheme-1/6fbfef97-e918-498f-ada3-7cd5bd3b4abb/placeHolder":"","QueryScheme/query-scheme-1/410bbc35-42ac-465b-9258-2486973e07b3":"单重","QueryScheme/query-scheme-1/410bbc35-42ac-465b-9258-2486973e07b3/placeHolder":"","QueryScheme/query-scheme-1/25a87f38-1186-40a9-82f9-8733152c68f0":"总重","QueryScheme/query-scheme-1/25a87f38-1186-40a9-82f9-8733152c68f0/placeHolder":"","QueryScheme/query-scheme-1/1dd4d820-9384-476c-8deb-8430863fd623":"直径","QueryScheme/query-scheme-1/1dd4d820-9384-476c-8deb-8430863fd623/placeHolder":"","QueryScheme/query-scheme-1/c2af96ab-b719-4bb0-80d3-d1001e738a1d":"壁厚","QueryScheme/query-scheme-1/c2af96ab-b719-4bb0-80d3-d1001e738a1d/placeHolder":"","QueryScheme/query-scheme-1/d58d56c0-72f5-4846-94fd-68b6cab0de7c":"长度","QueryScheme/query-scheme-1/d58d56c0-72f5-4846-94fd-68b6cab0de7c/placeHolder":"","QueryScheme/query-scheme-1/819eb9c2-430e-4d09-9342-59c28b2c4523":"宽度","QueryScheme/query-scheme-1/819eb9c2-430e-4d09-9342-59c28b2c4523/placeHolder":"","QueryScheme/query-scheme-1/bec660b0-bbce-4d4d-830c-ce05ef5d3dc6":"高度","QueryScheme/query-scheme-1/bec660b0-bbce-4d4d-830c-ce05ef5d3dc6/placeHolder":"","QueryScheme/query-scheme-1/479e46d6-6ce6-453f-9681-af6feb491aab":"厚度","QueryScheme/query-scheme-1/479e46d6-6ce6-453f-9681-af6feb491aab/placeHolder":"","QueryScheme/query-scheme-1/772a6a52-9d43-4a83-9934-617ea23c53f9":"下料尺寸","QueryScheme/query-scheme-1/772a6a52-9d43-4a83-9934-617ea23c53f9/placeHolder":"","QueryScheme/query-scheme-1/f9e49ac4-7fad-42cf-9f01-fb4eac71a86b":"工艺路线","QueryScheme/query-scheme-1/f9e49ac4-7fad-42cf-9f01-fb4eac71a86b/placeHolder":"","QueryScheme/query-scheme-1/152a947a-a2e1-402a-9ea7-7abd5f74f2ed":"PLM零件规格","QueryScheme/query-scheme-1/152a947a-a2e1-402a-9ea7-7abd5f74f2ed/placeHolder":"","QueryScheme/query-scheme-1/2da1b11c-a8fd-42e9-acd9-64dfa3dda119":"移出库区","QueryScheme/query-scheme-1/2da1b11c-a8fd-42e9-acd9-64dfa3dda119/placeHolder":"","QueryScheme/query-scheme-1/92cc5682-6187-4740-981d-801e8d6a6b85":"主键","QueryScheme/query-scheme-1/92cc5682-6187-4740-981d-801e8d6a6b85/placeHolder":"","QueryScheme/query-scheme-1/9d9edfc4-c4b7-4b47-b9d9-80cf6354004e":"库区名称","QueryScheme/query-scheme-1/9d9edfc4-c4b7-4b47-b9d9-80cf6354004e/placeHolder":"","QueryScheme/query-scheme-1/e478f7b3-5f67-483b-bbd4-a411db1226c8":"库区编码","QueryScheme/query-scheme-1/e478f7b3-5f67-483b-bbd4-a411db1226c8/placeHolder":"","QueryScheme/query-scheme-1/65df3767-dddd-4a26-8e4c-e6dc6559efcc":"移入库区","QueryScheme/query-scheme-1/65df3767-dddd-4a26-8e4c-e6dc6559efcc/placeHolder":"","QueryScheme/query-scheme-1/43d04bc3-cd39-42cc-accf-4006bfba9b9c":"主键","QueryScheme/query-scheme-1/43d04bc3-cd39-42cc-accf-4006bfba9b9c/placeHolder":"","QueryScheme/query-scheme-1/fcf65086-ed93-4c1b-bcd5-4f6b6d2a90b6":"库区名称","QueryScheme/query-scheme-1/fcf65086-ed93-4c1b-bcd5-4f6b6d2a90b6/placeHolder":"","QueryScheme/query-scheme-1/53c2664d-7fe0-4880-aa0e-02ebe86ba64a":"库区编码","QueryScheme/query-scheme-1/53c2664d-7fe0-4880-aa0e-02ebe86ba64a/placeHolder":"","QueryScheme/query-scheme-1/5d145e2f-0b19-439a-b802-21bca6bb5a19":"移出货位","QueryScheme/query-scheme-1/5d145e2f-0b19-439a-b802-21bca6bb5a19/placeHolder":"","QueryScheme/query-scheme-1/1dff17f2-eb90-430c-86f5-96d8e8b6053b":"主键","QueryScheme/query-scheme-1/1dff17f2-eb90-430c-86f5-96d8e8b6053b/placeHolder":"","QueryScheme/query-scheme-1/560f0d4e-3d17-4bc5-a4ca-c835037c16bc":"货位","QueryScheme/query-scheme-1/560f0d4e-3d17-4bc5-a4ca-c835037c16bc/placeHolder":"","QueryScheme/query-scheme-1/995083d5-db65-457b-ad76-63aefcc5e56b":"移入货位","QueryScheme/query-scheme-1/995083d5-db65-457b-ad76-63aefcc5e56b/placeHolder":"","QueryScheme/query-scheme-1/f5ddcf5d-3d85-44dd-937b-f90b74a1decd":"主键","QueryScheme/query-scheme-1/f5ddcf5d-3d85-44dd-937b-f90b74a1decd/placeHolder":"","QueryScheme/query-scheme-1/dfcd8da0-d96a-4177-9585-6ac25040dbe7":"货位","QueryScheme/query-scheme-1/dfcd8da0-d96a-4177-9585-6ac25040dbe7/placeHolder":"","QueryScheme/query-scheme-1/7c13dbc0-3dff-4d03-a67a-cd565905931f":"移出箱号","QueryScheme/query-scheme-1/7c13dbc0-3dff-4d03-a67a-cd565905931f/placeHolder":"","QueryScheme/query-scheme-1/8f9893a0-c03e-4f92-b77a-10088f5262ef":"移入箱号","QueryScheme/query-scheme-1/8f9893a0-c03e-4f92-b77a-10088f5262ef/placeHolder":"","QueryScheme/query-scheme-1/111a9c4c-c060-4fbb-b7e5-9e4ecc7d08b9":"移库时间","QueryScheme/query-scheme-1/111a9c4c-c060-4fbb-b7e5-9e4ecc7d08b9/placeHolder":"","QueryScheme/query-scheme-1/f1c0c990-cbd0-415b-b9b5-2dd85c02e3d8":"创建人","QueryScheme/query-scheme-1/f1c0c990-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder":"","QueryScheme/query-scheme-1/f1c0c990-1961-459e-8e08-c613ea144d1c":"创建时间","QueryScheme/query-scheme-1/f1c0c990-1961-459e-8e08-c613ea144d1c/placeHolder":"","QueryScheme/query-scheme-1/f1c0c990-db7d-4441-a911-2d11ca7e8a44":"最后修改人","QueryScheme/query-scheme-1/f1c0c990-db7d-4441-a911-2d11ca7e8a44/placeHolder":"","QueryScheme/query-scheme-1/f1c0c990-495b-4f29-a8fa-30644dd72fe6":"最后修改时间","QueryScheme/query-scheme-1/f1c0c990-495b-4f29-a8fa-30644dd72fe6/placeHolder":"","QueryScheme/query-scheme-1/32a9a412-2e6e-47ad-ae68-1dc45773f95f":"操作人员","QueryScheme/query-scheme-1/32a9a412-2e6e-47ad-ae68-1dc45773f95f/placeHolder":"","QueryScheme/query-scheme-1/dd51e85d-caea-4959-967b-80dacea75bc7":"ID","QueryScheme/query-scheme-1/dd51e85d-caea-4959-967b-80dacea75bc7/placeHolder":"","QueryScheme/query-scheme-1/02c5bb1b-2573-4b3a-8992-39df2bafef17":"名称","QueryScheme/query-scheme-1/02c5bb1b-2573-4b3a-8992-39df2bafef17/placeHolder":"","QueryScheme/query-scheme-1/9c589468-4299-4fc8-b2cd-1022434a083e":"编号","QueryScheme/query-scheme-1/9c589468-4299-4fc8-b2cd-1022434a083e/placeHolder":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"零件移库明细","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-view":"查看","button-delete":"删除","page-main":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momTaskId_76b780bf_38cg":"任务编号","momWarehouseId_MomWarehouseId_MomWarehouseName_e0252b04_kmez":"仓库名称","momProductionPlan_MomProductionPlan_momJobNumber_9e6bd70e_folj":"工号","momProductionPlan_MomProductionPlan_momPartsDrawingNumber_517829cb_67p9":"部件图号","momProductionPlan_MomProductionPlan_momPartsDrawingName_fae0a322_67bj":"部件名称","momPartList_MomPartList_Drawing_88ccb60c_6h89":"图号(零件图)","momPartList_MomPartList_CompCode_fe8b1727_rtc2":"零件编码","momPartList_MomPartList_CompName_a3f5de54_316y":"零件名称","momReservoirAreaOut_MomReservoirAreaOut_MomReservoirAreaName_9d9edfc4_v7yj":"库区名称","momReservoirAreaIn_MomReservoirAreaIn_MomReservoirAreaName_fcf65086_2r7t":"库区名称","momGoodsAllocationOut_MomGoodsAllocationOut_MomGoodsAllocation_560f0d4e_es9u":"货位","momGoodsAllocationIn_MomGoodsAllocationIn_MomGoodsAllocation_dfcd8da0_upyn":"货位","momBoxNoOut_7c13dbc0_y8xs":"移出箱号","momBoxNoIn_8f9893a0_vaqf":"移入箱号","momDataTime_111a9c4c_w316":"移库时间","momHandledBy_MomHandledBy_Name_02c5bb1b_d7su":"名称","momNumber_ba2c8146_s3o9":"移库数量"}};
export const scope = "";

@Pipe({ name: 'lang' })
export class LangPipe implements PipeTransform {
  constructor(private translate: TranslateService, private http: HttpClient) { }
  transform(key: string, langCode: string, defaultValue?: string, useScope?: boolean) {
    if(useScope === true && scope) {
      key = scope + "_" + key;
    }
    
    const translateValue = this.translate.instant(key);
    if (translateValue == "JitI18nDefaultValue") {
      return defaultValue ? defaultValue : "";
    }

    return translateValue;
  }
}
@Pipe({ name: 'safeHtml' })
export class SafeHtmlPipe implements PipeTransform {
  constructor(private sanitizer: DomSanitizer) { }
  transform(url) {
    if (!url) {
      url = "";
    }
    return this.sanitizer.bypassSecurityTrustResourceUrl(url);
  }
}
@Injectable()
export class LangService {
  constructor(private translate: TranslateService) { }
  transform(key: string, langCode: string, defaultValue?: string, useScope?: boolean) {
    if(useScope === true && scope) {
      key = scope + "_" + key;
    }
    
    const translateValue = this.translate.instant(key);
    if (translateValue == "JitI18nDefaultValue") {
      return defaultValue ? defaultValue : "";
    }

    return translateValue;
  }

  getCurrentLanguage() {
    return this.translate.currentLang;
  }

}

@Injectable()
export class TranslateResolveService implements Resolve<any>{

  constructor(private translate: TranslateService, private http: HttpClient) {
    translate.defaultLang = 'zh-CHS';
    translate.setTranslation('zh-CHS', lang['zh-CHS']);
  }

  resolve(route: ActivatedRouteSnapshot, state: RouterStateSnapshot): Observable<any> {
    let langCode = localStorage.getItem('languageCode');
    if (!langCode) {
      langCode = "zh-CHS";
    }
    if (langCode == "zh-CHS" || (this.translate.defaultLang === langCode && this.translate.currentLoader == createTranslateLoader(this.http,null))) {
      this.translate.setTranslation('zh-CHS', lang['zh-CHS']);
      return of(this.translate[langCode]);
    } else {
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglfgmljejkljcrk-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "dgmomglwjljejkljykmx/" + langCode + ".json";
          data.forEach((item) => {
            if (item.category == "i18n" && item.key == versionKey) {
              currentVersion = item.value;
            }
          });
        }

        this.translate.defaultLang = langCode;
        this.translate.currentLang = langCode;
        this.translate.currentLoader = createTranslateLoader(this.http, currentVersion);

    let tran = this.translate.getTranslation(langCode).pipe(catchError(err => {
      console.error("read resource file failed,please check!!! "+ err);
      return of(err);
    }));
    return tran;
      }));
      return httpOb;
    }
  }
}
