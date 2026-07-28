
import { Pipe, PipeTransform, Injectable } from '@angular/core';
import { TranslateService } from '@ngx-translate/core';
import { TranslateHttpLoader } from '@ngx-translate/http-loader';
import { Resolve, ActivatedRouteSnapshot, RouterStateSnapshot } from '@angular/router';
import { Observable, of } from 'rxjs';
import { catchError, switchMap } from "rxjs/operators";
import { HttpClient } from '@angular/common/http';
import { DomSanitizer} from '@angular/platform-browser';
export function createTranslateLoader(http: HttpClient,version:string) {
  let versionSuffix = "";
  if (version) {
    versionSuffix = "?v=" + version;
  }
  return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyjcsjhmys-front/dgyjychangefactorsfromz/i18n/', '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"button-view":"查看","momChangeTime_7f3fb61c_4cq3":"换模时间","QueryScheme/query-scheme-1/7f3fb61c-b1b6-4707-bc0d-7e67f74b44c0":"换模时间","QueryScheme/query-scheme-1/7f3fb61c-b1b6-4707-bc0d-7e67f74b44c0/placeHolder":"","root-component":"","root-layout":"","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/filterText":"筛选","QueryScheme/query-scheme-1/8fd6f5c3-28d0-4456-a00d-c7eb07db1f23":"主键","QueryScheme/query-scheme-1/8fd6f5c3-28d0-4456-a00d-c7eb07db1f23/placeHolder":"","QueryScheme/query-scheme-1/86b46c92-9264-4bfb-9bc2-cae1c3a22747":"版本","QueryScheme/query-scheme-1/86b46c92-9264-4bfb-9bc2-cae1c3a22747/placeHolder":"","QueryScheme/query-scheme-1/fb915bd4-2942-4160-9df8-9d67b031041c":"备用字段1","QueryScheme/query-scheme-1/fb915bd4-2942-4160-9df8-9d67b031041c/placeHolder":"","QueryScheme/query-scheme-1/6a708f0e-6c1a-4071-b300-79f5958589ec":"备用字段2","QueryScheme/query-scheme-1/6a708f0e-6c1a-4071-b300-79f5958589ec/placeHolder":"","QueryScheme/query-scheme-1/2471dae3-a426-42b8-bf5f-4591a3bd08c1":"备用字段3","QueryScheme/query-scheme-1/2471dae3-a426-42b8-bf5f-4591a3bd08c1/placeHolder":"","QueryScheme/query-scheme-1/62b4c6df-9a72-4562-b6ed-6aa6f77f7943":"备用字段4","QueryScheme/query-scheme-1/62b4c6df-9a72-4562-b6ed-6aa6f77f7943/placeHolder":"","QueryScheme/query-scheme-1/ec7fa7f4-7c5d-470c-87a8-d2b6ca992663":"备用字段5","QueryScheme/query-scheme-1/ec7fa7f4-7c5d-470c-87a8-d2b6ca992663/placeHolder":"","QueryScheme/query-scheme-1/a7a10aac-2ce3-4b75-a152-75d82f9f0399":"备用字段6","QueryScheme/query-scheme-1/a7a10aac-2ce3-4b75-a152-75d82f9f0399/placeHolder":"","QueryScheme/query-scheme-1/9fd62c88-9e6e-4512-9bbc-79dfb435da6e":"备用字段7","QueryScheme/query-scheme-1/9fd62c88-9e6e-4512-9bbc-79dfb435da6e/placeHolder":"","QueryScheme/query-scheme-1/9093b8bf-0de1-4d3d-80c5-6690941d0bfe":"备用字段8","QueryScheme/query-scheme-1/9093b8bf-0de1-4d3d-80c5-6690941d0bfe/placeHolder":"","QueryScheme/query-scheme-1/ca12b912-b1c8-4ddd-b4ed-d0aae3ef85fb":"备用字段9","QueryScheme/query-scheme-1/ca12b912-b1c8-4ddd-b4ed-d0aae3ef85fb/placeHolder":"","QueryScheme/query-scheme-1/dbd2c8c4-d3fc-46fa-a1db-1b4c1fe89fe4":"备用字段10","QueryScheme/query-scheme-1/dbd2c8c4-d3fc-46fa-a1db-1b4c1fe89fe4/placeHolder":"","QueryScheme/query-scheme-1/4be9e370-cbd0-415b-b9b5-2dd85c02e3d8":"创建人","QueryScheme/query-scheme-1/4be9e370-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder":"","QueryScheme/query-scheme-1/4be9e370-1961-459e-8e08-c613ea144d1c":"创建时间","QueryScheme/query-scheme-1/4be9e370-1961-459e-8e08-c613ea144d1c/placeHolder":"","QueryScheme/query-scheme-1/4be9e370-db7d-4441-a911-2d11ca7e8a44":"最后修改人","QueryScheme/query-scheme-1/4be9e370-db7d-4441-a911-2d11ca7e8a44/placeHolder":"","QueryScheme/query-scheme-1/4be9e370-495b-4f29-a8fa-30644dd72fe6":"最后修改时间","QueryScheme/query-scheme-1/4be9e370-495b-4f29-a8fa-30644dd72fe6/placeHolder":"","QueryScheme/query-scheme-1/1ad9b52b-ce52-40dd-af91-b5a8f37d9b6e":"数据状态(0:有效，1:无效)","QueryScheme/query-scheme-1/1ad9b52b-ce52-40dd-af91-b5a8f37d9b6e/placeHolder":"","QueryScheme/query-scheme-1/1ad9b52b-ce52-40dd-af91-b5a8f37d9b6e/control/enumValues/true":"true","QueryScheme/query-scheme-1/1ad9b52b-ce52-40dd-af91-b5a8f37d9b6e/control/enumValues/false":"false","QueryScheme/query-scheme-1/224fe727-ab19-4106-b7ed-0e4f3ff22d14":"所属工厂","QueryScheme/query-scheme-1/224fe727-ab19-4106-b7ed-0e4f3ff22d14/placeHolder":"","QueryScheme/query-scheme-1/c6c1da04-9330-4dbf-a968-acfa17bee490":"工厂名称","QueryScheme/query-scheme-1/c6c1da04-9330-4dbf-a968-acfa17bee490/placeHolder":"","QueryScheme/query-scheme-1/2a59c843-bfe7-4ca7-b7c9-b0ce77138175":"所属工作中心","QueryScheme/query-scheme-1/2a59c843-bfe7-4ca7-b7c9-b0ce77138175/placeHolder":"","QueryScheme/query-scheme-1/112ce25c-7811-4ca7-b8da-3a854f97862b":"工作中心名称","QueryScheme/query-scheme-1/112ce25c-7811-4ca7-b8da-3a854f97862b/placeHolder":"","QueryScheme/query-scheme-1/bb05aa48-78e9-42e5-99e4-3bf8746fd353":"换模因素","QueryScheme/query-scheme-1/bb05aa48-78e9-42e5-99e4-3bf8746fd353/placeHolder":"","QueryScheme/query-scheme-1/bb05aa48-78e9-42e5-99e4-3bf8746fd353/control/enumValues/0":"管子外径变化","QueryScheme/query-scheme-1/bb05aa48-78e9-42e5-99e4-3bf8746fd353/control/enumValues/1":"管子壁厚变换 ","QueryScheme/query-scheme-1/bb05aa48-78e9-42e5-99e4-3bf8746fd353/control/enumValues/2":"弯管半径变化","QueryScheme/query-scheme-1/bb05aa48-78e9-42e5-99e4-3bf8746fd353/control/enumValues/3":"管子规格变化","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"换模因素主页","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-delete":"删除","page-main":"","modalcontainer_4310":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momFactoryName_MomFactoryName_MomFactoryName_c6c1da04_01oc":"工厂名称","momWorkCenterName_MomWorkCenterName_MomWorkCenterName_112ce25c_4g0q":"工作中心名称","momChangeFactors_bb05aa48_fy0z":"换模因素","GridField/momChangeFactors_bb05aa48_fy0z/enumData/0":"管子外径变化","GridField/momChangeFactors_bb05aa48_fy0z/enumData/1":"管子壁厚变换 ","GridField/momChangeFactors_bb05aa48_fy0z/enumData/2":"弯管半径变化","GridField/momChangeFactors_bb05aa48_fy0z/enumData/3":"管子规格变化","momChangeTimes_7be5baed_02u5":"换模时间","momCreateEdit_CreatedBy_4be9e370_ldit":"创建人","momCreateEdit_CreatedOn_4be9e370_78nd":"创建时间","momCreateEdit_LastChangedBy_4be9e370_qylc":"最后修改人","momCreateEdit_LastChangedOn_4be9e370_ak2k":"最后修改时间","momLineManagemen_MomLineManagemen_MomLineName_54627ba3_frbl":"产线名称","modalcontainer_4310_dgyjychangefactorsfromt_TextBox/momFactoryName_MomFactoryName_MomFactoryName_f15e3db9_jkkl/placeHolder":"","modalcontainer_4310_dgyjychangefactorsfromt_TextBox/momWorkCenterName_MomWorkCenterName_MomWorkCenterName_e3095388_cssy/placeHolder":"","modalcontainer_4310_dgyjychangefactorsfromt_TextBox/momChangeTime_723253fd_0ftd/placeHolder":"","modalcontainer_4310_dgyjychangefactorsfromt_momChangeTime_723253fd_0ftd":"换模时间","modalcontainer_4310_dgyjychangefactorsfromt_NumberSpinner/momChangeTime_723253fd_0ftd/placeHolder":"","modalcontainer_4310_dgyjychangefactorsfromt_TextBox/momChangeFactors_8571a0b8_aqoa/placeHolder":"","modalcontainer_4310_dgyjychangefactorsfromt_root-component":"","modalcontainer_4310_dgyjychangefactorsfromt_root-layout":"","modalcontainer_4310_dgyjychangefactorsfromt_page-header":"","modalcontainer_4310_dgyjychangefactorsfromt_header-nav":"","modalcontainer_4310_dgyjychangefactorsfromt_header-title-container":"","modalcontainer_4310_dgyjychangefactorsfromt_page-header-title":"","modalcontainer_4310_dgyjychangefactorsfromt_title":"换模因素维护","modalcontainer_4310_dgyjychangefactorsfromt_page-header-toolbar":"","modalcontainer_4310_dgyjychangefactorsfromt_button-save":"保存","modalcontainer_4310_dgyjychangefactorsfromt_button-cancel":"取消","modalcontainer_4310_dgyjychangefactorsfromt_main-container":"","modalcontainer_4310_dgyjychangefactorsfromt_like-card-container":"","modalcontainer_4310_dgyjychangefactorsfromt_basic-form-component-ref":"","modalcontainer_4310_dgyjychangefactorsfromt_basic-form-component":"","modalcontainer_4310_dgyjychangefactorsfromt_basic-form-section":"","modalcontainer_4310_dgyjychangefactorsfromt_Section/basic-form-section/mainTitle":"基本信息","modalcontainer_4310_dgyjychangefactorsfromt_Section/basic-form-section/subTitle":"","modalcontainer_4310_dgyjychangefactorsfromt_basic-form-layout":"","modalcontainer_4310_dgyjychangefactorsfromt_momFactoryName_MomFactoryName_MomFactoryName_f15e3db9_jkkl":"工厂名称","modalcontainer_4310_dgyjychangefactorsfromt_LookupEdit/momFactoryName_MomFactoryName_MomFactoryName_f15e3db9_jkkl/placeHolder":"","modalcontainer_4310_dgyjychangefactorsfromt_LookupEdit/momFactoryName_MomFactoryName_MomFactoryName_f15e3db9_jkkl/dialogTitle":"","modalcontainer_4310_dgyjychangefactorsfromt_momWorkCenterName_MomWorkCenterName_MomWorkCenterName_e3095388_cssy":"工作中心名称","modalcontainer_4310_dgyjychangefactorsfromt_LookupEdit/momWorkCenterName_MomWorkCenterName_MomWorkCenterName_e3095388_cssy/placeHolder":"","modalcontainer_4310_dgyjychangefactorsfromt_LookupEdit/momWorkCenterName_MomWorkCenterName_MomWorkCenterName_e3095388_cssy/dialogTitle":"","modalcontainer_4310_dgyjychangefactorsfromt_momChangeFactors_8571a0b8_aqoa":"换模因素","modalcontainer_4310_dgyjychangefactorsfromt_EnumField/momChangeFactors_8571a0b8_aqoa/placeHolder":"","modalcontainer_4310_dgyjychangefactorsfromt_EnumField/momChangeFactors_8571a0b8_aqoa/enumData/0":"管子外径变化","modalcontainer_4310_dgyjychangefactorsfromt_EnumField/momChangeFactors_8571a0b8_aqoa/enumData/1":"管子壁厚变换 ","modalcontainer_4310_dgyjychangefactorsfromt_EnumField/momChangeFactors_8571a0b8_aqoa/enumData/2":"弯管半径变化","modalcontainer_4310_dgyjychangefactorsfromt_EnumField/momChangeFactors_8571a0b8_aqoa/enumData/3":"管子规格变化","modalcontainer_4310_dgyjychangefactorsfromt_momChangeTimes_8cd808a2_uv4f":"换模时间(h)","modalcontainer_4310_dgyjychangefactorsfromt_NumberSpinner/momChangeTimes_8cd808a2_uv4f/placeHolder":"","modalcontainer_4310_dgyjychangefactorsfromt_momLineManagemen_MomLineManagemen_MomLineName_4ca590b0_1k19":"产线名称","modalcontainer_4310_dgyjychangefactorsfromt_LookupEdit/momLineManagemen_MomLineManagemen_MomLineName_4ca590b0_1k19/placeHolder":"","modalcontainer_4310_dgyjychangefactorsfromt_LookupEdit/momLineManagemen_MomLineManagemen_MomLineName_4ca590b0_1k19/dialogTitle":""}};

@Pipe({ name: 'lang' })
export class LangPipe implements PipeTransform {
  constructor(private translate: TranslateService, private http: HttpClient) { }
  transform(key: string, langCode: string, defaultValue?: string) {
      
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
  transform(key: string, langCode: string, defaultValue?: string) {
    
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
      const httpOb = this.http.get("/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyjcsjhmys-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "dgyjychangefactorsfromz/" + langCode + ".json";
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
