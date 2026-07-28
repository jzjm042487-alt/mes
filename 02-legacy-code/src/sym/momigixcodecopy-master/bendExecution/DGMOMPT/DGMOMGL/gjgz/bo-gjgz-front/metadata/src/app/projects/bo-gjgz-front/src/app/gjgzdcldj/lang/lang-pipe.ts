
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-gjgz-front/gjgzdcldj/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"root-component":"","root-layout":"","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/filterText":"筛选","QueryScheme/query-scheme-1/83695755-857f-4699-b6c2-fcbbeb954b9b":"主键","QueryScheme/query-scheme-1/83695755-857f-4699-b6c2-fcbbeb954b9b/placeHolder":"","QueryScheme/query-scheme-1/3b8275cf-8101-45f5-b64e-8014425c9b11":"版本","QueryScheme/query-scheme-1/3b8275cf-8101-45f5-b64e-8014425c9b11/placeHolder":"","QueryScheme/query-scheme-1/452d7a6f-cbd0-415b-b9b5-2dd85c02e3d8":"创建人","QueryScheme/query-scheme-1/452d7a6f-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder":"","QueryScheme/query-scheme-1/452d7a6f-1961-459e-8e08-c613ea144d1c":"创建时间","QueryScheme/query-scheme-1/452d7a6f-1961-459e-8e08-c613ea144d1c/placeHolder":"","QueryScheme/query-scheme-1/452d7a6f-db7d-4441-a911-2d11ca7e8a44":"最后修改人","QueryScheme/query-scheme-1/452d7a6f-db7d-4441-a911-2d11ca7e8a44/placeHolder":"","QueryScheme/query-scheme-1/452d7a6f-495b-4f29-a8fa-30644dd72fe6":"最后修改时间","QueryScheme/query-scheme-1/452d7a6f-495b-4f29-a8fa-30644dd72fe6/placeHolder":"","QueryScheme/query-scheme-1/282242a9-5095-4e32-b674-7d304461c101":"数据状态（0：有效 1：无效）","QueryScheme/query-scheme-1/282242a9-5095-4e32-b674-7d304461c101/placeHolder":"","QueryScheme/query-scheme-1/282242a9-5095-4e32-b674-7d304461c101/control/enumValues/true":"true","QueryScheme/query-scheme-1/282242a9-5095-4e32-b674-7d304461c101/control/enumValues/false":"false","QueryScheme/query-scheme-1/d7b56249-0406-440d-a1d6-6fadefc166d2":"出入库明细表ID","QueryScheme/query-scheme-1/d7b56249-0406-440d-a1d6-6fadefc166d2/placeHolder":"","QueryScheme/query-scheme-1/68fe6892-8e57-42ae-ad97-db67b029cc18":"更换还回状态","QueryScheme/query-scheme-1/68fe6892-8e57-42ae-ad97-db67b029cc18/placeHolder":"","QueryScheme/query-scheme-1/68fe6892-8e57-42ae-ad97-db67b029cc18/control/enumValues/0":"更换","QueryScheme/query-scheme-1/68fe6892-8e57-42ae-ad97-db67b029cc18/control/enumValues/1":"归还","QueryScheme/query-scheme-1/68fe6892-8e57-42ae-ad97-db67b029cc18/control/enumValues/2":"报废","QueryScheme/query-scheme-1/d443b265-90e6-443d-9476-6a9c497b3a5b":"更换的库存ID","QueryScheme/query-scheme-1/d443b265-90e6-443d-9476-6a9c497b3a5b/placeHolder":"","QueryScheme/query-scheme-1/59d50d7e-03f1-4b3c-b206-e3c3a54a8704":"更换的工具ID","QueryScheme/query-scheme-1/59d50d7e-03f1-4b3c-b206-e3c3a54a8704/placeHolder":"","QueryScheme/query-scheme-1/5e1142ae-52df-42f7-b79a-3b20dc0c5269":"主键","QueryScheme/query-scheme-1/5e1142ae-52df-42f7-b79a-3b20dc0c5269/placeHolder":"","QueryScheme/query-scheme-1/818670c2-4659-4efd-ba73-7579e2868dd9":"物料编码/图号","QueryScheme/query-scheme-1/818670c2-4659-4efd-ba73-7579e2868dd9/placeHolder":"","QueryScheme/query-scheme-1/acd08c61-48d4-4c08-b32f-6ce3dccfeaef":"物料名称","QueryScheme/query-scheme-1/acd08c61-48d4-4c08-b32f-6ce3dccfeaef/placeHolder":"","QueryScheme/query-scheme-1/4109cd00-528c-424d-b2bc-f1155306e19d":"物料类型","QueryScheme/query-scheme-1/4109cd00-528c-424d-b2bc-f1155306e19d/placeHolder":"","QueryScheme/query-scheme-1/16f49e07-0636-4bd6-8ebd-a1e4492575fc":"型号","QueryScheme/query-scheme-1/16f49e07-0636-4bd6-8ebd-a1e4492575fc/placeHolder":"","QueryScheme/query-scheme-1/ef05ba3b-6e7f-4de8-a777-81e9b51a13ba":"规格","QueryScheme/query-scheme-1/ef05ba3b-6e7f-4de8-a777-81e9b51a13ba/placeHolder":"","QueryScheme/query-scheme-1/1c4c6ead-46cc-4a30-9469-4988220dbf16":"分类","QueryScheme/query-scheme-1/1c4c6ead-46cc-4a30-9469-4988220dbf16/placeHolder":"","QueryScheme/query-scheme-1/14529932-4176-4e9d-8207-d9aa195a5388":"单位","QueryScheme/query-scheme-1/14529932-4176-4e9d-8207-d9aa195a5388/placeHolder":"","QueryScheme/query-scheme-1/d0011838-b87f-4cdd-a1d4-5a7da8edae0c":"更换时间","QueryScheme/query-scheme-1/d0011838-b87f-4cdd-a1d4-5a7da8edae0c/placeHolder":"","QueryScheme/query-scheme-1/94e47059-ed51-4bca-a5b6-019d6584fd05":"更换人（库管）","QueryScheme/query-scheme-1/94e47059-ed51-4bca-a5b6-019d6584fd05/placeHolder":"","QueryScheme/query-scheme-1/3c6d6a8a-c485-4709-a4fd-dc48f8c49a1c":"更换原因","QueryScheme/query-scheme-1/3c6d6a8a-c485-4709-a4fd-dc48f8c49a1c/placeHolder":"","QueryScheme/query-scheme-1/50dd3d72-117d-450d-b73b-0b1de08461f4":"预计还回时间","QueryScheme/query-scheme-1/50dd3d72-117d-450d-b73b-0b1de08461f4/placeHolder":"","QueryScheme/query-scheme-1/e4fd2d38-dab0-4d7a-8555-2cf9b40fbfe1":"更换/还回数量","QueryScheme/query-scheme-1/e4fd2d38-dab0-4d7a-8555-2cf9b40fbfe1/placeHolder":"","QueryScheme/query-scheme-1/168b656a-056f-46ef-9b6c-ac9e2ca3b187":"实际还回时间","QueryScheme/query-scheme-1/168b656a-056f-46ef-9b6c-ac9e2ca3b187/placeHolder":"","QueryScheme/query-scheme-1/5668c239-b38b-410f-9aea-618346cc234e":"库区ID","QueryScheme/query-scheme-1/5668c239-b38b-410f-9aea-618346cc234e/placeHolder":"","QueryScheme/query-scheme-1/bb87afc9-ecd9-4a9a-93df-15bd2310c0f1":"主键","QueryScheme/query-scheme-1/bb87afc9-ecd9-4a9a-93df-15bd2310c0f1/placeHolder":"","QueryScheme/query-scheme-1/bdd0bd12-34ba-487c-ad79-b169fcdd81b1":"库区编码","QueryScheme/query-scheme-1/bdd0bd12-34ba-487c-ad79-b169fcdd81b1/placeHolder":"","QueryScheme/query-scheme-1/42a8e00e-5011-4d61-a86f-c8daed581f96":"库区名称","QueryScheme/query-scheme-1/42a8e00e-5011-4d61-a86f-c8daed581f96/placeHolder":"","QueryScheme/query-scheme-1/6b97fe9f-4491-4e3d-92f8-e63dd1bc5bc5":"库区类型","QueryScheme/query-scheme-1/6b97fe9f-4491-4e3d-92f8-e63dd1bc5bc5/placeHolder":"","QueryScheme/query-scheme-1/6b97fe9f-4491-4e3d-92f8-e63dd1bc5bc5/control/enumValues/0":"普通存储","QueryScheme/query-scheme-1/6b97fe9f-4491-4e3d-92f8-e63dd1bc5bc5/control/enumValues/1":"烘焙存储","QueryScheme/query-scheme-1/6b97fe9f-4491-4e3d-92f8-e63dd1bc5bc5/control/enumValues/2":"在制品存储","QueryScheme/query-scheme-1/6b97fe9f-4491-4e3d-92f8-e63dd1bc5bc5/control/enumValues/3":"超期检修存储","QueryScheme/query-scheme-1/6b97fe9f-4491-4e3d-92f8-e63dd1bc5bc5/control/enumValues/4":"报废存储","QueryScheme/query-scheme-1/d0624424-ecac-4fa5-99fd-4bdd300d0a0d":"货位ID","QueryScheme/query-scheme-1/d0624424-ecac-4fa5-99fd-4bdd300d0a0d/placeHolder":"","QueryScheme/query-scheme-1/ce75d768-458f-4f91-a4f4-c438eaad0574":"主键","QueryScheme/query-scheme-1/ce75d768-458f-4f91-a4f4-c438eaad0574/placeHolder":"","QueryScheme/query-scheme-1/c32e143f-55c7-41d4-b577-3990068943fd":"货位","QueryScheme/query-scheme-1/c32e143f-55c7-41d4-b577-3990068943fd/placeHolder":"","QueryScheme/query-scheme-1/044c4868-952a-4d41-943f-607a33b0aec6":"仓库名称","QueryScheme/query-scheme-1/044c4868-952a-4d41-943f-607a33b0aec6/placeHolder":"","QueryScheme/query-scheme-1/ce701753-2bdd-4ac2-8824-6abf69787fce":"库区信息","QueryScheme/query-scheme-1/ce701753-2bdd-4ac2-8824-6abf69787fce/placeHolder":"","QueryScheme/query-scheme-1/9f23b5cb-d26d-4625-9265-613791f2b9d4":"是否通过（0：通过 1：不通过）","QueryScheme/query-scheme-1/9f23b5cb-d26d-4625-9265-613791f2b9d4/placeHolder":"","QueryScheme/query-scheme-1/1bf7b5aa-6932-4cc7-83c3-57165041c611":"所属车间ID","QueryScheme/query-scheme-1/1bf7b5aa-6932-4cc7-83c3-57165041c611/placeHolder":"","QueryScheme/query-scheme-1/1934aedb-ea5f-4a1e-88a7-e79d26333c82":"处理类型（0：报废 1：维修）","QueryScheme/query-scheme-1/1934aedb-ea5f-4a1e-88a7-e79d26333c82/placeHolder":"","QueryScheme/query-scheme-1/a24759a8-a76c-489a-b943-99bb4efbcc48":"处理状态","QueryScheme/query-scheme-1/a24759a8-a76c-489a-b943-99bb4efbcc48/placeHolder":"","QueryScheme/query-scheme-1/a24759a8-a76c-489a-b943-99bb4efbcc48/control/enumValues/0":"待处理","QueryScheme/query-scheme-1/a24759a8-a76c-489a-b943-99bb4efbcc48/control/enumValues/1":"已处理","QueryScheme/query-scheme-1/07b8617c-3507-4443-ba4f-59230b6ecad2":"处理人","QueryScheme/query-scheme-1/07b8617c-3507-4443-ba4f-59230b6ecad2/placeHolder":"","QueryScheme/query-scheme-1/4ee2122b-156e-43ed-9946-5317592680aa":"ID","QueryScheme/query-scheme-1/4ee2122b-156e-43ed-9946-5317592680aa/placeHolder":"","QueryScheme/query-scheme-1/b2a4eb57-8e79-4e36-b32f-a9ef3c114e84":"编号","QueryScheme/query-scheme-1/b2a4eb57-8e79-4e36-b32f-a9ef3c114e84/placeHolder":"","QueryScheme/query-scheme-1/5fdf273d-bd77-4dfd-b378-d7134fd10a4b":"名称","QueryScheme/query-scheme-1/5fdf273d-bd77-4dfd-b378-d7134fd10a4b/placeHolder":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"工具工装待处理单据列表","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-view":"查看","button-delete":"删除","page-main":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momReplaceReturnState_68fe6892_kc7o":"更换还回状态","GridField/momReplaceReturnState_68fe6892_kc7o/enumData/0":"更换","GridField/momReplaceReturnState_68fe6892_kc7o/enumData/1":"归还","GridField/momReplaceReturnState_68fe6892_kc7o/enumData/2":"报废","momToolinaId_MomToolinaId_MomMaterialCode_818670c2_ovvu":"物料编码/图号","momToolinaId_MomToolinaId_MomMaterialName_acd08c61_s7nd":"物料名称","momToolinaId_MomToolinaId_MomMaterialType_4109cd00_lnn1":"物料类型","momToolinaId_MomToolinaId_MomModelNumber_16f49e07_x4t1":"型号","momToolinaId_MomToolinaId_MomSpecification_ef05ba3b_ukvx":"规格","momToolinaId_MomToolinaId_MomType_1c4c6ead_sgg3":"分类","momToolinaId_MomToolinaId_MomUnit_14529932_g5gi":"单位","momReplacementTime_d0011838_cla7":"更换时间","momReplacement_94e47059_e4d5":"更换人（库管）","momReplaceReason_3c6d6a8a_bdsx":"更换原因","momReturnTime_50dd3d72_v6ny":"预计还回时间","momNumber_e4fd2d38_emuu":"更换/还回数量","momRealReturnTime_168b656a_zede":"实际还回时间","momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName_42a8e00e_ej1a":"库区名称","momGoodSalLocationId_MomGoodSalLocationId_MomWarehouseName_044c4868_syua":"仓库名称","momPassOrNotPass_9f23b5cb_lduh":"是否通过（0：通过 1：不通过）","momProcessType_1934aedb_pfhf":"处理类型（0：报废 1：维修）","momProcessState_a24759a8_ycqy":"处理状态","GridField/momProcessState_a24759a8_ycqy/enumData/0":"待处理","GridField/momProcessState_a24759a8_ycqy/enumData/1":"已处理","momProcessUser_MomProcessUser_Name_5fdf273d_6ehb":"名称"}};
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-gjgz-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "gjgzdcldj/" + langCode + ".json";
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
