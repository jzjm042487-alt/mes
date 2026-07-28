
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglfgmljejkljcrk-front/partslistinventory/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"root-component":"","root-layout":"","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/filterText":"筛选","QueryScheme/query-scheme-1/eb55f6e7-cafe-42d1-a293-0d11301d24c3":"主键","QueryScheme/query-scheme-1/eb55f6e7-cafe-42d1-a293-0d11301d24c3/placeHolder":"","QueryScheme/query-scheme-1/5547f159-95c8-4049-a6c1-810257ae3257":"版本","QueryScheme/query-scheme-1/5547f159-95c8-4049-a6c1-810257ae3257/placeHolder":"","QueryScheme/query-scheme-1/2f2df651-8376-43ca-b2b7-a20306bd6cb9":"仓库id","QueryScheme/query-scheme-1/2f2df651-8376-43ca-b2b7-a20306bd6cb9/placeHolder":"","QueryScheme/query-scheme-1/71de508b-34ea-421a-8431-cc76bfbaf4c4":"主键","QueryScheme/query-scheme-1/71de508b-34ea-421a-8431-cc76bfbaf4c4/placeHolder":"","QueryScheme/query-scheme-1/a8a713e7-e6c0-4985-bd4a-ed76e5591ac9":"仓库名称","QueryScheme/query-scheme-1/a8a713e7-e6c0-4985-bd4a-ed76e5591ac9/placeHolder":"","QueryScheme/query-scheme-1/02e51dd3-5ad5-4ef6-92b1-07738180076a":"仓库编码","QueryScheme/query-scheme-1/02e51dd3-5ad5-4ef6-92b1-07738180076a/placeHolder":"","QueryScheme/query-scheme-1/2d026127-62e0-4b7c-b757-aa713ac7482f":"库区id","QueryScheme/query-scheme-1/2d026127-62e0-4b7c-b757-aa713ac7482f/placeHolder":"","QueryScheme/query-scheme-1/c92c6579-2204-4500-9385-3866d44682f8":"主键","QueryScheme/query-scheme-1/c92c6579-2204-4500-9385-3866d44682f8/placeHolder":"","QueryScheme/query-scheme-1/96bc908c-4b18-491b-a388-6e324ec9d544":"库区编码","QueryScheme/query-scheme-1/96bc908c-4b18-491b-a388-6e324ec9d544/placeHolder":"","QueryScheme/query-scheme-1/8423a107-1b53-431d-b8f3-550e92841d0a":"库区名称","QueryScheme/query-scheme-1/8423a107-1b53-431d-b8f3-550e92841d0a/placeHolder":"","QueryScheme/query-scheme-1/f968a2fe-94ec-4e44-8c8d-917759d4a9cf":"库区类型","QueryScheme/query-scheme-1/f968a2fe-94ec-4e44-8c8d-917759d4a9cf/placeHolder":"","QueryScheme/query-scheme-1/f968a2fe-94ec-4e44-8c8d-917759d4a9cf/control/enumValues/0":"普通存储","QueryScheme/query-scheme-1/f968a2fe-94ec-4e44-8c8d-917759d4a9cf/control/enumValues/1":"烘焙存储","QueryScheme/query-scheme-1/f968a2fe-94ec-4e44-8c8d-917759d4a9cf/control/enumValues/2":"在制品存储","QueryScheme/query-scheme-1/f968a2fe-94ec-4e44-8c8d-917759d4a9cf/control/enumValues/3":"超期检修存储","QueryScheme/query-scheme-1/c130bc53-01e1-48f9-b388-e56882a1e678":"入库货位","QueryScheme/query-scheme-1/c130bc53-01e1-48f9-b388-e56882a1e678/placeHolder":"","QueryScheme/query-scheme-1/5b4726bb-8047-430c-be49-8b7a8c188761":"主键","QueryScheme/query-scheme-1/5b4726bb-8047-430c-be49-8b7a8c188761/placeHolder":"","QueryScheme/query-scheme-1/e70515c6-121e-4fee-aa46-5ac5fbf4b0e0":"货位","QueryScheme/query-scheme-1/e70515c6-121e-4fee-aa46-5ac5fbf4b0e0/placeHolder":"","QueryScheme/query-scheme-1/8defe892-1072-4537-912a-73e1b8c61347":"生产计划id","QueryScheme/query-scheme-1/8defe892-1072-4537-912a-73e1b8c61347/placeHolder":"","QueryScheme/query-scheme-1/3c3081c1-d6ae-4ccd-9571-f38f8e2569d4":"主键","QueryScheme/query-scheme-1/3c3081c1-d6ae-4ccd-9571-f38f8e2569d4/placeHolder":"","QueryScheme/query-scheme-1/3b1dcf4a-078e-4a76-a806-e09459f45fde":"工号","QueryScheme/query-scheme-1/3b1dcf4a-078e-4a76-a806-e09459f45fde/placeHolder":"","QueryScheme/query-scheme-1/e285c885-1fe7-48ee-bd0a-c2fc344d0b15":"部件图号","QueryScheme/query-scheme-1/e285c885-1fe7-48ee-bd0a-c2fc344d0b15/placeHolder":"","QueryScheme/query-scheme-1/77060d23-2c4b-404c-8c6b-4e88759311de":"部件名称","QueryScheme/query-scheme-1/77060d23-2c4b-404c-8c6b-4e88759311de/placeHolder":"","QueryScheme/query-scheme-1/aa137326-0e36-45dd-b365-4e1b7ad4a8c5":"零件清单id","QueryScheme/query-scheme-1/aa137326-0e36-45dd-b365-4e1b7ad4a8c5/placeHolder":"","QueryScheme/query-scheme-1/f59893c3-5e6b-46c8-a7cf-b3039694001a":"主键","QueryScheme/query-scheme-1/f59893c3-5e6b-46c8-a7cf-b3039694001a/placeHolder":"","QueryScheme/query-scheme-1/cee99903-f2a2-4a7f-bc1f-2729915ed0a2":"出产车间","QueryScheme/query-scheme-1/cee99903-f2a2-4a7f-bc1f-2729915ed0a2/placeHolder":"","QueryScheme/query-scheme-1/39636742-6b17-4ac6-9280-bec1995263dc":"零件图号","QueryScheme/query-scheme-1/39636742-6b17-4ac6-9280-bec1995263dc/placeHolder":"","QueryScheme/query-scheme-1/90cc863e-531a-4909-bfb2-533e844aaaa3":"零件编码","QueryScheme/query-scheme-1/90cc863e-531a-4909-bfb2-533e844aaaa3/placeHolder":"","QueryScheme/query-scheme-1/781b09eb-a6d2-42bb-9086-47694c2adb6a":"零件名称","QueryScheme/query-scheme-1/781b09eb-a6d2-42bb-9086-47694c2adb6a/placeHolder":"","QueryScheme/query-scheme-1/45872715-5201-4026-976e-e9acc7f28bc1":"数量","QueryScheme/query-scheme-1/45872715-5201-4026-976e-e9acc7f28bc1/placeHolder":"","QueryScheme/query-scheme-1/6af72e3b-6c24-449a-907b-e0e41479351c":"材料","QueryScheme/query-scheme-1/6af72e3b-6c24-449a-907b-e0e41479351c/placeHolder":"","QueryScheme/query-scheme-1/bdd89b50-8572-4285-b489-df8581fbceeb":"单重","QueryScheme/query-scheme-1/bdd89b50-8572-4285-b489-df8581fbceeb/placeHolder":"","QueryScheme/query-scheme-1/43c9b123-0567-4677-94da-af3a0773d6b9":"直径","QueryScheme/query-scheme-1/43c9b123-0567-4677-94da-af3a0773d6b9/placeHolder":"","QueryScheme/query-scheme-1/9a14b467-8f88-41b6-8955-6705f61f790e":"壁厚","QueryScheme/query-scheme-1/9a14b467-8f88-41b6-8955-6705f61f790e/placeHolder":"","QueryScheme/query-scheme-1/331d9112-f646-49b0-9dd5-367dd5b24537":"长度","QueryScheme/query-scheme-1/331d9112-f646-49b0-9dd5-367dd5b24537/placeHolder":"","QueryScheme/query-scheme-1/b445c246-0574-41dd-bedf-d798b1b5735a":"宽度","QueryScheme/query-scheme-1/b445c246-0574-41dd-bedf-d798b1b5735a/placeHolder":"","QueryScheme/query-scheme-1/142340b4-2206-4f7d-bc2b-f9595fb188db":"高度","QueryScheme/query-scheme-1/142340b4-2206-4f7d-bc2b-f9595fb188db/placeHolder":"","QueryScheme/query-scheme-1/4d56114a-4db9-4275-8091-0172b3ab0aa8":"下料尺寸","QueryScheme/query-scheme-1/4d56114a-4db9-4275-8091-0172b3ab0aa8/placeHolder":"","QueryScheme/query-scheme-1/9a5187aa-f2f8-453d-922a-2d3d0e0ae1b0":"工艺路线","QueryScheme/query-scheme-1/9a5187aa-f2f8-453d-922a-2d3d0e0ae1b0/placeHolder":"","QueryScheme/query-scheme-1/451c6bfa-f57e-4afc-866e-b1c245f1ed39":"厚度","QueryScheme/query-scheme-1/451c6bfa-f57e-4afc-866e-b1c245f1ed39/placeHolder":"","QueryScheme/query-scheme-1/528649a4-8b66-4ed7-b947-e51f88a2cbdf":"当前库存","QueryScheme/query-scheme-1/528649a4-8b66-4ed7-b947-e51f88a2cbdf/placeHolder":"","QueryScheme/query-scheme-1/b63d127d-cbd0-415b-b9b5-2dd85c02e3d8":"创建人","QueryScheme/query-scheme-1/b63d127d-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder":"","QueryScheme/query-scheme-1/b63d127d-1961-459e-8e08-c613ea144d1c":"创建时间","QueryScheme/query-scheme-1/b63d127d-1961-459e-8e08-c613ea144d1c/placeHolder":"","QueryScheme/query-scheme-1/b63d127d-db7d-4441-a911-2d11ca7e8a44":"最后修改人","QueryScheme/query-scheme-1/b63d127d-db7d-4441-a911-2d11ca7e8a44/placeHolder":"","QueryScheme/query-scheme-1/b63d127d-495b-4f29-a8fa-30644dd72fe6":"最后修改时间","QueryScheme/query-scheme-1/b63d127d-495b-4f29-a8fa-30644dd72fe6/placeHolder":"","QueryScheme/query-scheme-1/f45e80f5-184c-491f-aa0c-bb66cf4680e0":"箱号","QueryScheme/query-scheme-1/f45e80f5-184c-491f-aa0c-bb66cf4680e0/placeHolder":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"零件清单库存","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-view":"查看","button-delete":"删除","page-main":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momPartList_MomPartList_Drawing_39636742_0y0l":"零件图号","momPartList_MomPartList_CompName_781b09eb_40mk":"零件名称","momPartList_MomPartList_Mrl_6af72e3b_s9xz":"材料","momPartList_MomPartList_SingleWeight_bdd89b50_gxyv":"单重","momPartList_MomPartList_Diameter_43c9b123_8ha2":"直径","momPartList_MomPartList_WallThick_9a14b467_wdep":"壁厚","momPartList_MomPartList_Len_331d9112_4w6j":"长度","momPartList_MomPartList_Width_b445c246_okmv":"宽度","momPartList_MomPartList_Height_142340b4_hcdz":"高度","momPartList_MomPartList_BlankSize_4d56114a_dz10":"下料尺寸","momPartList_MomPartList_RouteLine_9a5187aa_v2nw":"工艺路线","momPartList_MomPartList_Thick_451c6bfa_cbcm":"厚度","momCurrentInventory_528649a4_g70n":"当前库存"}};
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
          const versionKey = "partslistinventory/" + langCode + ".json";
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
