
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyzzjy-front/dgmomglyjyzzjyfromz/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"button-view":"查看","toolBarItem-6ap2":"按钮","QueryScheme/query-scheme-1/filterText":"筛选","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/af0e905f-873f-4eec-95c6-9cd85d9d879e":"主键","QueryScheme/query-scheme-1/af0e905f-873f-4eec-95c6-9cd85d9d879e/placeHolder":"","QueryScheme/query-scheme-1/2b998f37-5523-4ec1-9e00-de89e5da3f51":"版本","QueryScheme/query-scheme-1/2b998f37-5523-4ec1-9e00-de89e5da3f51/placeHolder":"","QueryScheme/query-scheme-1/e2dacfd9-bbe8-4957-bb59-3d21126bdbbc":"备用字段1","QueryScheme/query-scheme-1/e2dacfd9-bbe8-4957-bb59-3d21126bdbbc/placeHolder":"","QueryScheme/query-scheme-1/2f8216b8-a926-4130-b868-78ceeed75a83":"备用字段2","QueryScheme/query-scheme-1/2f8216b8-a926-4130-b868-78ceeed75a83/placeHolder":"","QueryScheme/query-scheme-1/13f402f6-dfba-477a-b0a1-54cbf49ac841":"备用字段3","QueryScheme/query-scheme-1/13f402f6-dfba-477a-b0a1-54cbf49ac841/placeHolder":"","QueryScheme/query-scheme-1/8fa54d2e-805e-4d6c-a7c7-f938e18d89d5":"备用字段4","QueryScheme/query-scheme-1/8fa54d2e-805e-4d6c-a7c7-f938e18d89d5/placeHolder":"","QueryScheme/query-scheme-1/97177654-572e-4159-a3eb-c0f2ffe9af5f":"备用字段5","QueryScheme/query-scheme-1/97177654-572e-4159-a3eb-c0f2ffe9af5f/placeHolder":"","QueryScheme/query-scheme-1/104f664c-4192-431c-a75d-78114ce56312":"备用字段6","QueryScheme/query-scheme-1/104f664c-4192-431c-a75d-78114ce56312/placeHolder":"","QueryScheme/query-scheme-1/66c4a658-4c98-4f5e-b18f-97baf64f0467":"备用字段7","QueryScheme/query-scheme-1/66c4a658-4c98-4f5e-b18f-97baf64f0467/placeHolder":"","QueryScheme/query-scheme-1/7f7adccf-eac6-4d26-b559-914f3f64da58":"备用字段8","QueryScheme/query-scheme-1/7f7adccf-eac6-4d26-b559-914f3f64da58/placeHolder":"","QueryScheme/query-scheme-1/cca44570-aaa1-4401-9eb1-96d3a07ebd90":"备用字段9","QueryScheme/query-scheme-1/cca44570-aaa1-4401-9eb1-96d3a07ebd90/placeHolder":"","QueryScheme/query-scheme-1/9be0bf40-c159-4c55-9ca5-93dcb356786a":"备用字段10","QueryScheme/query-scheme-1/9be0bf40-c159-4c55-9ca5-93dcb356786a/placeHolder":"","QueryScheme/query-scheme-1/152ed220-cbd0-415b-b9b5-2dd85c02e3d8":"创建人","QueryScheme/query-scheme-1/152ed220-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder":"","QueryScheme/query-scheme-1/152ed220-1961-459e-8e08-c613ea144d1c":"创建时间","QueryScheme/query-scheme-1/152ed220-1961-459e-8e08-c613ea144d1c/placeHolder":"","QueryScheme/query-scheme-1/152ed220-db7d-4441-a911-2d11ca7e8a44":"最后修改人","QueryScheme/query-scheme-1/152ed220-db7d-4441-a911-2d11ca7e8a44/placeHolder":"","QueryScheme/query-scheme-1/152ed220-495b-4f29-a8fa-30644dd72fe6":"最后修改时间","QueryScheme/query-scheme-1/152ed220-495b-4f29-a8fa-30644dd72fe6/placeHolder":"","QueryScheme/query-scheme-1/626dbd81-efae-4a74-8060-82f7d25a6ec5":"数据状态(0:有效，1:无效)","QueryScheme/query-scheme-1/626dbd81-efae-4a74-8060-82f7d25a6ec5/placeHolder":"","QueryScheme/query-scheme-1/626dbd81-efae-4a74-8060-82f7d25a6ec5/control/enumValues/true":"true","QueryScheme/query-scheme-1/626dbd81-efae-4a74-8060-82f7d25a6ec5/control/enumValues/false":"false","QueryScheme/query-scheme-1/77384410-8655-42be-b01a-3fc515eb7d6e":"状态","QueryScheme/query-scheme-1/77384410-8655-42be-b01a-3fc515eb7d6e/placeHolder":"","QueryScheme/query-scheme-1/77384410-8655-42be-b01a-3fc515eb7d6e/control/enumValues/0":"启用","QueryScheme/query-scheme-1/77384410-8655-42be-b01a-3fc515eb7d6e/control/enumValues/1":"停用","QueryScheme/query-scheme-1/1dd33e2e-a539-4f4d-9774-5e2add3bf171":"标准分类","QueryScheme/query-scheme-1/1dd33e2e-a539-4f4d-9774-5e2add3bf171/placeHolder":"","QueryScheme/query-scheme-1/1dd33e2e-a539-4f4d-9774-5e2add3bf171/control/enumValues/0":"制造标准","QueryScheme/query-scheme-1/1dd33e2e-a539-4f4d-9774-5e2add3bf171/control/enumValues/1":"检验标准","QueryScheme/query-scheme-1/1dd33e2e-a539-4f4d-9774-5e2add3bf171/control/enumValues/2":"制造/检验标准","QueryScheme/query-scheme-1/b497a20b-84eb-46de-bfea-69ccf4bad09c":"标准编码","QueryScheme/query-scheme-1/b497a20b-84eb-46de-bfea-69ccf4bad09c/placeHolder":"","QueryScheme/query-scheme-1/ba711b38-ffe4-4df9-8cc8-088ea08e2fc9":"标准名称","QueryScheme/query-scheme-1/ba711b38-ffe4-4df9-8cc8-088ea08e2fc9/placeHolder":"","QueryScheme/query-scheme-1/33b60e28-8fc5-4da2-9e58-131ba4d6e30c":"标准类型","QueryScheme/query-scheme-1/33b60e28-8fc5-4da2-9e58-131ba4d6e30c/placeHolder":"","QueryScheme/query-scheme-1/33b60e28-8fc5-4da2-9e58-131ba4d6e30c/control/enumValues/0":"法规","QueryScheme/query-scheme-1/33b60e28-8fc5-4da2-9e58-131ba4d6e30c/control/enumValues/1":"行业标准","QueryScheme/query-scheme-1/33b60e28-8fc5-4da2-9e58-131ba4d6e30c/control/enumValues/2":"公司标准","QueryScheme/query-scheme-1/33b60e28-8fc5-4da2-9e58-131ba4d6e30c/control/enumValues/3":"国标","QueryScheme/query-scheme-1/33b60e28-8fc5-4da2-9e58-131ba4d6e30c/control/enumValues/4":"欧标","QueryScheme/query-scheme-1/33b60e28-8fc5-4da2-9e58-131ba4d6e30c/control/enumValues/5":"阿斯米","QueryScheme/query-scheme-1/33b60e28-8fc5-4da2-9e58-131ba4d6e30c/control/enumValues/6":"民用核电 ","QueryScheme/query-scheme-pjti/1dd33e2e-a539-4f4d-9774-5e2add3bf171/control/enumValues/3":"硬度壁厚","root-component":"","root-layout":"","query-scheme-container-pjti":"","Section/query-scheme-container-pjti/mainTitle":"","Section/query-scheme-container-pjti/subTitle":"","query-scheme-pjti":"默认筛选方案","QueryScheme/query-scheme-pjti/1dd33e2e-a539-4f4d-9774-5e2add3bf171":"标准分类","QueryScheme/query-scheme-pjti/1dd33e2e-a539-4f4d-9774-5e2add3bf171/placeHolder":"","QueryScheme/query-scheme-pjti/1dd33e2e-a539-4f4d-9774-5e2add3bf171/control/enumValues/0":"制造标准","QueryScheme/query-scheme-pjti/1dd33e2e-a539-4f4d-9774-5e2add3bf171/control/enumValues/1":"检验标准","QueryScheme/query-scheme-pjti/1dd33e2e-a539-4f4d-9774-5e2add3bf171/control/enumValues/2":"制造/检验标准","QueryScheme/query-scheme-pjti/b497a20b-84eb-46de-bfea-69ccf4bad09c":"标准编码","QueryScheme/query-scheme-pjti/b497a20b-84eb-46de-bfea-69ccf4bad09c/placeHolder":"","QueryScheme/query-scheme-pjti/ba711b38-ffe4-4df9-8cc8-088ea08e2fc9":"标准名称","QueryScheme/query-scheme-pjti/ba711b38-ffe4-4df9-8cc8-088ea08e2fc9/placeHolder":"","QueryScheme/query-scheme-pjti/33b60e28-8fc5-4da2-9e58-131ba4d6e30c":"标准类型","QueryScheme/query-scheme-pjti/33b60e28-8fc5-4da2-9e58-131ba4d6e30c/placeHolder":"","QueryScheme/query-scheme-pjti/33b60e28-8fc5-4da2-9e58-131ba4d6e30c/control/enumValues/0":"法规","QueryScheme/query-scheme-pjti/33b60e28-8fc5-4da2-9e58-131ba4d6e30c/control/enumValues/1":"行业标准","QueryScheme/query-scheme-pjti/33b60e28-8fc5-4da2-9e58-131ba4d6e30c/control/enumValues/2":"公司标准","QueryScheme/query-scheme-pjti/33b60e28-8fc5-4da2-9e58-131ba4d6e30c/control/enumValues/3":"国标","QueryScheme/query-scheme-pjti/33b60e28-8fc5-4da2-9e58-131ba4d6e30c/control/enumValues/4":"欧标","QueryScheme/query-scheme-pjti/33b60e28-8fc5-4da2-9e58-131ba4d6e30c/control/enumValues/5":"阿斯米","QueryScheme/query-scheme-pjti/33b60e28-8fc5-4da2-9e58-131ba4d6e30c/control/enumValues/6":"民用核电 ","QueryScheme/query-scheme-pjti/33b60e28-8fc5-4da2-9e58-131ba4d6e30c/control/enumValues/7":"硬度壁厚","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"制造检验标准主页","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-delete":"删除","page-main":"","modalcontainer_3371":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momState_77384410_tdy4":"状态","GridField/momState_77384410_tdy4/enumData/0":"启用","GridField/momState_77384410_tdy4/enumData/1":"停用","momLLevelCode_b497a20b_w05h":"标准编码","momLevelName_ba711b38_kh5i":"标准名称","momLevelType_33b60e28_txsn":"标准类型","GridField/momLevelType_33b60e28_txsn/enumData/0":"法规","GridField/momLevelType_33b60e28_txsn/enumData/1":"行业标准","GridField/momLevelType_33b60e28_txsn/enumData/2":"公司标准","GridField/momLevelType_33b60e28_txsn/enumData/3":"国标","GridField/momLevelType_33b60e28_txsn/enumData/4":"欧标","GridField/momLevelType_33b60e28_txsn/enumData/5":"阿斯米","GridField/momLevelType_33b60e28_txsn/enumData/6":"民用核电 ","GridField/momLevelType_33b60e28_txsn/enumData/7":"硬度壁厚","momLevelSort_1dd33e2e_x7uo":"标准分类","GridField/momLevelSort_1dd33e2e_x7uo/enumData/0":"制造标准","GridField/momLevelSort_1dd33e2e_x7uo/enumData/1":"检验标准","GridField/momLevelSort_1dd33e2e_x7uo/enumData/2":"制造/检验标准","GridField/momLevelSort_1dd33e2e_x7uo/enumData/3":"硬度壁厚","momNotes_54e623e7_qcj5":"备注","momCreateEdit_CreatedBy_152ed220_leb0":"创建人","momCreateEdit_CreatedOn_152ed220_2cpm":"创建时间","momCreateEdit_LastChangedBy_152ed220_3syj":"最后修改人","momCreateEdit_LastChangedOn_152ed220_a3yx":"最后修改时间","modalcontainer_3371_dgmomglyjyzzjyfromt_TextBox/momLevelType_ada98b78_4cht/placeHolder":"","modalcontainer_3371_dgmomglyjyzzjyfromt_EnumField/momLevelSort_5934ebca_phqz/enumData/3":"硬度壁厚","modalcontainer_3371_dgmomglyjyzzjyfromt_root-component":"","modalcontainer_3371_dgmomglyjyzzjyfromt_root-layout":"","modalcontainer_3371_dgmomglyjyzzjyfromt_page-header":"","modalcontainer_3371_dgmomglyjyzzjyfromt_header-nav":"","modalcontainer_3371_dgmomglyjyzzjyfromt_header-title-container":"","modalcontainer_3371_dgmomglyjyzzjyfromt_page-header-title":"","modalcontainer_3371_dgmomglyjyzzjyfromt_title":"制造检验标准弹框","modalcontainer_3371_dgmomglyjyzzjyfromt_page-header-toolbar":"","modalcontainer_3371_dgmomglyjyzzjyfromt_button-save":"保存","modalcontainer_3371_dgmomglyjyzzjyfromt_button-cancel":"取消","modalcontainer_3371_dgmomglyjyzzjyfromt_main-container":"","modalcontainer_3371_dgmomglyjyzzjyfromt_like-card-container":"","modalcontainer_3371_dgmomglyjyzzjyfromt_basic-form-component-ref":"","modalcontainer_3371_dgmomglyjyzzjyfromt_basic-form-component":"","modalcontainer_3371_dgmomglyjyzzjyfromt_basic-form-section":"","modalcontainer_3371_dgmomglyjyzzjyfromt_Section/basic-form-section/mainTitle":"基本信息","modalcontainer_3371_dgmomglyjyzzjyfromt_Section/basic-form-section/subTitle":"","modalcontainer_3371_dgmomglyjyzzjyfromt_basic-form-layout":"","modalcontainer_3371_dgmomglyjyzzjyfromt_momLevelSort_5934ebca_phqz":"标准分类","modalcontainer_3371_dgmomglyjyzzjyfromt_EnumField/momLevelSort_5934ebca_phqz/placeHolder":"","modalcontainer_3371_dgmomglyjyzzjyfromt_EnumField/momLevelSort_5934ebca_phqz/enumData/0":"制造标准","modalcontainer_3371_dgmomglyjyzzjyfromt_EnumField/momLevelSort_5934ebca_phqz/enumData/1":"检验标准","modalcontainer_3371_dgmomglyjyzzjyfromt_EnumField/momLevelSort_5934ebca_phqz/enumData/2":"制造/检验标准","modalcontainer_3371_dgmomglyjyzzjyfromt_momLLevelCode_bd969e5c_c516":"标准编码","modalcontainer_3371_dgmomglyjyzzjyfromt_TextBox/momLLevelCode_bd969e5c_c516/placeHolder":"","modalcontainer_3371_dgmomglyjyzzjyfromt_momLevelName_2eed3336_vmyu":"标准名称","modalcontainer_3371_dgmomglyjyzzjyfromt_TextBox/momLevelName_2eed3336_vmyu/placeHolder":"","modalcontainer_3371_dgmomglyjyzzjyfromt_momLevelType_ada98b78_4cht":"标准类型","modalcontainer_3371_dgmomglyjyzzjyfromt_EnumField/momLevelType_ada98b78_4cht/placeHolder":"","modalcontainer_3371_dgmomglyjyzzjyfromt_EnumField/momLevelType_ada98b78_4cht/enumData/0":"法规","modalcontainer_3371_dgmomglyjyzzjyfromt_EnumField/momLevelType_ada98b78_4cht/enumData/1":"行业标准","modalcontainer_3371_dgmomglyjyzzjyfromt_EnumField/momLevelType_ada98b78_4cht/enumData/2":"公司标准","modalcontainer_3371_dgmomglyjyzzjyfromt_EnumField/momLevelType_ada98b78_4cht/enumData/3":"国标","modalcontainer_3371_dgmomglyjyzzjyfromt_EnumField/momLevelType_ada98b78_4cht/enumData/4":"欧标","modalcontainer_3371_dgmomglyjyzzjyfromt_EnumField/momLevelType_ada98b78_4cht/enumData/5":"阿斯米","modalcontainer_3371_dgmomglyjyzzjyfromt_EnumField/momLevelType_ada98b78_4cht/enumData/6":"民用核电 ","modalcontainer_3371_dgmomglyjyzzjyfromt_EnumField/momLevelType_ada98b78_4cht/enumData/7":"硬度壁厚","modalcontainer_3371_dgmomglyjyzzjyfromt_momNotes_39715e01_rvhk":"备注","modalcontainer_3371_dgmomglyjyzzjyfromt_MultiTextBox/momNotes_39715e01_rvhk/placeHolder":""}};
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyzzjy-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "dgmomglyjyzzjyfromz/" + langCode + ".json";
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
