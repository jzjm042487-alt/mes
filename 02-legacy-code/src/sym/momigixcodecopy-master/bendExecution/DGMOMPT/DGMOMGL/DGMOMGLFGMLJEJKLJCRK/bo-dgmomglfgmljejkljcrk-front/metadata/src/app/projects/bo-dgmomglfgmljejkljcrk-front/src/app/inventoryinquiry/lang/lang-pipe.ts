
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglfgmljejkljcrk-front/inventoryinquiry/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"QueryScheme/query-scheme-1/43374a4e-56d5-437c-8fc1-09af6d95869a":"当前库存","QueryScheme/query-scheme-1/43374a4e-56d5-437c-8fc1-09af6d95869a/placeHolder":"","momCurrentInventory_43374a4e_95ds":"当前库存","root-component":"","root-layout":"","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/filterText":"筛选","QueryScheme/query-scheme-1/ea0a5704-b301-41e8-bf2d-b923f4e3d2f1":"主键","QueryScheme/query-scheme-1/ea0a5704-b301-41e8-bf2d-b923f4e3d2f1/placeHolder":"","QueryScheme/query-scheme-1/b8b352c1-566b-4363-93bc-a125aeb962f5":"版本","QueryScheme/query-scheme-1/b8b352c1-566b-4363-93bc-a125aeb962f5/placeHolder":"","QueryScheme/query-scheme-1/2f2df651-8376-43ca-b2b7-a20306bd6cb9":"仓库id","QueryScheme/query-scheme-1/2f2df651-8376-43ca-b2b7-a20306bd6cb9/placeHolder":"","QueryScheme/query-scheme-1/6e6c5a15-6d0f-418a-9e16-8bac633b6a55":"主键","QueryScheme/query-scheme-1/6e6c5a15-6d0f-418a-9e16-8bac633b6a55/placeHolder":"","QueryScheme/query-scheme-1/c033c5c7-f15b-4571-93f8-2d0d357346ed":"仓库名称","QueryScheme/query-scheme-1/c033c5c7-f15b-4571-93f8-2d0d357346ed/placeHolder":"","QueryScheme/query-scheme-1/c42762c5-a08f-48c9-9d30-9df3408cac8f":"仓库编码","QueryScheme/query-scheme-1/c42762c5-a08f-48c9-9d30-9df3408cac8f/placeHolder":"","QueryScheme/query-scheme-1/2d026127-62e0-4b7c-b757-aa713ac7482f":"库区id","QueryScheme/query-scheme-1/2d026127-62e0-4b7c-b757-aa713ac7482f/placeHolder":"","QueryScheme/query-scheme-1/15280a95-11e0-4a4c-82c4-d54d12118a9e":"主键","QueryScheme/query-scheme-1/15280a95-11e0-4a4c-82c4-d54d12118a9e/placeHolder":"","QueryScheme/query-scheme-1/3dfab183-6b1d-498a-b9f1-8826b03e628c":"库区编码","QueryScheme/query-scheme-1/3dfab183-6b1d-498a-b9f1-8826b03e628c/placeHolder":"","QueryScheme/query-scheme-1/f0e58da9-86ef-4bf6-9885-8baf7c0ddd80":"库区名称","QueryScheme/query-scheme-1/f0e58da9-86ef-4bf6-9885-8baf7c0ddd80/placeHolder":"","QueryScheme/query-scheme-1/49b0e32c-8def-40a9-b0ed-aa8b46db1152":"库区类型","QueryScheme/query-scheme-1/49b0e32c-8def-40a9-b0ed-aa8b46db1152/placeHolder":"","QueryScheme/query-scheme-1/49b0e32c-8def-40a9-b0ed-aa8b46db1152/control/enumValues/0":"普通存储","QueryScheme/query-scheme-1/49b0e32c-8def-40a9-b0ed-aa8b46db1152/control/enumValues/1":"烘焙存储","QueryScheme/query-scheme-1/49b0e32c-8def-40a9-b0ed-aa8b46db1152/control/enumValues/2":"在制品存储","QueryScheme/query-scheme-1/49b0e32c-8def-40a9-b0ed-aa8b46db1152/control/enumValues/3":"超期检修存储","QueryScheme/query-scheme-1/c130bc53-01e1-48f9-b388-e56882a1e678":"入库货位","QueryScheme/query-scheme-1/c130bc53-01e1-48f9-b388-e56882a1e678/placeHolder":"","QueryScheme/query-scheme-1/7253a9ac-4e03-423b-9106-ddf92e11bcd3":"主键","QueryScheme/query-scheme-1/7253a9ac-4e03-423b-9106-ddf92e11bcd3/placeHolder":"","QueryScheme/query-scheme-1/a853a6da-206e-460d-844f-983722c7dd59":"货位","QueryScheme/query-scheme-1/a853a6da-206e-460d-844f-983722c7dd59/placeHolder":"","QueryScheme/query-scheme-1/8defe892-1072-4537-912a-73e1b8c61347":"生产计划id","QueryScheme/query-scheme-1/8defe892-1072-4537-912a-73e1b8c61347/placeHolder":"","QueryScheme/query-scheme-1/7491a43b-a486-4e45-89cb-4409b9e1d108":"主键","QueryScheme/query-scheme-1/7491a43b-a486-4e45-89cb-4409b9e1d108/placeHolder":"","QueryScheme/query-scheme-1/2c420f1f-3eb8-42b3-b159-b4e0d3ef2d86":"工号","QueryScheme/query-scheme-1/2c420f1f-3eb8-42b3-b159-b4e0d3ef2d86/placeHolder":"","QueryScheme/query-scheme-1/c0522179-0e8f-4995-b51e-a07d6770577c":"部件图号","QueryScheme/query-scheme-1/c0522179-0e8f-4995-b51e-a07d6770577c/placeHolder":"","QueryScheme/query-scheme-1/16de1341-32f4-43e2-b86e-0c4107ca2ae5":"部件名称","QueryScheme/query-scheme-1/16de1341-32f4-43e2-b86e-0c4107ca2ae5/placeHolder":"","QueryScheme/query-scheme-1/aa137326-0e36-45dd-b365-4e1b7ad4a8c5":"零件清单id","QueryScheme/query-scheme-1/aa137326-0e36-45dd-b365-4e1b7ad4a8c5/placeHolder":"","QueryScheme/query-scheme-1/fc5d8293-6daa-41cc-8ee4-0ddba80f42eb":"主键","QueryScheme/query-scheme-1/fc5d8293-6daa-41cc-8ee4-0ddba80f42eb/placeHolder":"","QueryScheme/query-scheme-1/11d4f255-4529-43e9-bc84-574e7fe9c86e":"出产车间","QueryScheme/query-scheme-1/11d4f255-4529-43e9-bc84-574e7fe9c86e/placeHolder":"","QueryScheme/query-scheme-1/eacfae3d-4228-4390-be0a-93aad16ea180":"零件图号","QueryScheme/query-scheme-1/eacfae3d-4228-4390-be0a-93aad16ea180/placeHolder":"","QueryScheme/query-scheme-1/70753c98-1aa7-4a6b-a6b3-b3d8a21e4f7a":"零件编码","QueryScheme/query-scheme-1/70753c98-1aa7-4a6b-a6b3-b3d8a21e4f7a/placeHolder":"","QueryScheme/query-scheme-1/9fef42db-608c-4a72-8592-40b2ceb1621d":"零件名称","QueryScheme/query-scheme-1/9fef42db-608c-4a72-8592-40b2ceb1621d/placeHolder":"","QueryScheme/query-scheme-1/5dc75c29-1eef-45aa-badb-13295253f5dc":"数量","QueryScheme/query-scheme-1/5dc75c29-1eef-45aa-badb-13295253f5dc/placeHolder":"","QueryScheme/query-scheme-1/1549ad05-8660-4f25-83ca-4f1734b60332":"材料","QueryScheme/query-scheme-1/1549ad05-8660-4f25-83ca-4f1734b60332/placeHolder":"","QueryScheme/query-scheme-1/109b76e2-7130-4f83-9307-1cb5b6f5d098":"单重","QueryScheme/query-scheme-1/109b76e2-7130-4f83-9307-1cb5b6f5d098/placeHolder":"","QueryScheme/query-scheme-1/951667e3-7e4a-4ef2-acb8-a1d2d3e16d2e":"直径","QueryScheme/query-scheme-1/951667e3-7e4a-4ef2-acb8-a1d2d3e16d2e/placeHolder":"","QueryScheme/query-scheme-1/e71e7ed2-4a00-4a84-aa93-1a450e8da6a5":"壁厚","QueryScheme/query-scheme-1/e71e7ed2-4a00-4a84-aa93-1a450e8da6a5/placeHolder":"","QueryScheme/query-scheme-1/7e000ec0-9965-4e37-a9d0-9587b52bcd79":"长度","QueryScheme/query-scheme-1/7e000ec0-9965-4e37-a9d0-9587b52bcd79/placeHolder":"","QueryScheme/query-scheme-1/6267c4b6-8a15-44e9-b0dc-53f681be137f":"宽度","QueryScheme/query-scheme-1/6267c4b6-8a15-44e9-b0dc-53f681be137f/placeHolder":"","QueryScheme/query-scheme-1/305a0e86-95dc-481d-9e62-7b31b653f765":"高度","QueryScheme/query-scheme-1/305a0e86-95dc-481d-9e62-7b31b653f765/placeHolder":"","QueryScheme/query-scheme-1/049e21c6-4638-462b-b302-9bce69bd8562":"下料尺寸","QueryScheme/query-scheme-1/049e21c6-4638-462b-b302-9bce69bd8562/placeHolder":"","QueryScheme/query-scheme-1/b3137644-c18b-4df9-93ab-fb614fc227c1":"工艺路线","QueryScheme/query-scheme-1/b3137644-c18b-4df9-93ab-fb614fc227c1/placeHolder":"","QueryScheme/query-scheme-1/37f538d0-fca7-46ff-b4f1-8c8f514b8996":"厚度","QueryScheme/query-scheme-1/37f538d0-fca7-46ff-b4f1-8c8f514b8996/placeHolder":"","QueryScheme/query-scheme-1/63caf5b3-cbd0-415b-b9b5-2dd85c02e3d8":"创建人","QueryScheme/query-scheme-1/63caf5b3-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder":"","QueryScheme/query-scheme-1/63caf5b3-1961-459e-8e08-c613ea144d1c":"创建时间","QueryScheme/query-scheme-1/63caf5b3-1961-459e-8e08-c613ea144d1c/placeHolder":"","QueryScheme/query-scheme-1/63caf5b3-db7d-4441-a911-2d11ca7e8a44":"最后修改人","QueryScheme/query-scheme-1/63caf5b3-db7d-4441-a911-2d11ca7e8a44/placeHolder":"","QueryScheme/query-scheme-1/63caf5b3-495b-4f29-a8fa-30644dd72fe6":"最后修改时间","QueryScheme/query-scheme-1/63caf5b3-495b-4f29-a8fa-30644dd72fe6/placeHolder":"","QueryScheme/query-scheme-1/fb28562c-cea4-4a98-9e3e-92fe7a0b95e7":"箱号","QueryScheme/query-scheme-1/fb28562c-cea4-4a98-9e3e-92fe7a0b95e7/placeHolder":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"库存查询","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-view":"查看","button-delete":"删除","page-main":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momWarehouseId_MomWarehouseId_MomWarehouseName_c033c5c7_n74c":"仓库名称","momReservoirArea_MomReservoirArea_MomReservoirAreaName_f0e58da9_ekt2":"库区名称","momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_a853a6da_2tnt":"货位","momPartList_MomPartList_Farm_11d4f255_i59r":"出产车间","momPartList_MomPartList_CompCode_70753c98_m2nh":"零件编码","momPartList_MomPartList_CompName_9fef42db_u3u8":"零件名称","momPartList_MomPartList_Mrl_1549ad05_t56u":"材料","momPartList_MomPartList_SingleWeight_109b76e2_lxcv":"单重","momPartList_MomPartList_Diameter_951667e3_y4hz":"直径","momPartList_MomPartList_WallThick_e71e7ed2_mcw8":"壁厚","momPartList_MomPartList_Len_7e000ec0_t52d":"长度","momPartList_MomPartList_Width_6267c4b6_xwnu":"宽度","momPartList_MomPartList_Height_305a0e86_a15z":"高度","momPartList_MomPartList_RouteLine_b3137644_xc2r":"工艺路线","momPartList_MomPartList_Thick_37f538d0_8rfe":"厚度","currentInventory_0e4f94a5_fb78":"当前库存"}};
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
          const versionKey = "inventoryinquiry/" + langCode + ".json";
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
