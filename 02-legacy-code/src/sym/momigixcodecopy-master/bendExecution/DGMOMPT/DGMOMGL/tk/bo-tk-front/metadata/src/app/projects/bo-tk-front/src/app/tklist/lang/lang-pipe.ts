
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-tk-front/tklist/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"题库列表","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-view":"查看","button-delete":"删除","main-container":"","content-splitter":"","content-list":"","left-data-grid-component-ref":"","content-main":"","right-data-grid-component-ref":"","modalcontainer_0366":"","left-data-grid-component":"","left-data-grid-section":"","Section/left-data-grid-section/mainTitle":"","Section/left-data-grid-section/subTitle":"","list-filter-container-zgaf":"","list-filter-zgaf":"","ListFilter/list-filter-zgaf/8d6f15d7-5df4-4a6e-8774-372b4ea02a88":"题目","ListFilter/list-filter-zgaf/8d6f15d7-5df4-4a6e-8774-372b4ea02a88/placeHolder":"","ListFilter/list-filter-zgaf/d3f43423-e9da-49a6-9d8c-c006f43dda92":"题目类型","ListFilter/list-filter-zgaf/d3f43423-e9da-49a6-9d8c-c006f43dda92/placeHolder":"","ListFilter/list-filter-zgaf/d3f43423-e9da-49a6-9d8c-c006f43dda92/control/enumValues/0":"单选","ListFilter/list-filter-zgaf/d3f43423-e9da-49a6-9d8c-c006f43dda92/control/enumValues/1":"多选","ListFilter/list-filter-zgaf/d3f43423-e9da-49a6-9d8c-c006f43dda92/control/enumValues/2":"判断","ListFilter/list-filter-zgaf/d3f43423-e9da-49a6-9d8c-c006f43dda92/control/enumValues/3":"计算题","ListFilter/list-filter-zgaf/d3f43423-e9da-49a6-9d8c-c006f43dda92/control/enumValues/4":"解答题","ListFilter/list-filter-zgaf/2bfcb3e6-e1e9-4add-a56a-2cc35feaf5da":"等级","ListFilter/list-filter-zgaf/2bfcb3e6-e1e9-4add-a56a-2cc35feaf5da/placeHolder":"","ListFilter/list-filter-zgaf/clearSelectedText":"清空筛选","left-data-grid":"","DataGrid/left-data-grid/lineNumberTitle":"","DataGrid/left-data-grid/OperateEditButton":"编辑","DataGrid/left-data-grid/OperateDeleteButton":"删除","DataGrid/left-data-grid/OperateColumn":"操作","topic_8d6f15d7_4ohj":"题目","topicType_d3f43423_u1pp":"题目类型","GridField/topicType_d3f43423_u1pp/enumData/0":"单选","GridField/topicType_d3f43423_u1pp/enumData/1":"多选","GridField/topicType_d3f43423_u1pp/enumData/2":"判断","GridField/topicType_d3f43423_u1pp/enumData/3":"计算题","GridField/topicType_d3f43423_u1pp/enumData/4":"解答题","grade_2bfcb3e6_6vhy":"等级","knowledgePoints_5ecad578_l2v2":"知识点","right-data-grid-component":"","right-data-grid-section":"","Section/right-data-grid-section/mainTitle":"","Section/right-data-grid-section/subTitle":"","right-data-grid":"","DataGrid/right-data-grid/lineNumberTitle":"","DataGrid/right-data-grid/OperateEditButton":"编辑","DataGrid/right-data-grid/OperateDeleteButton":"删除","DataGrid/right-data-grid/OperateColumn":"操作","momOption_5ab7f24a_rjaq":"选项","correctAnswer_a0c70676_6sba":"正确答案","GridField/correctAnswer_a0c70676_6sba/enumData/0":"否","GridField/correctAnswer_a0c70676_6sba/enumData/1":"是","analysis_90ac016b_o8d3":"解析","modalcontainer_0366_tkwh_TextBox/topicType_8f080c09_v2df/placeHolder":"","modalcontainer_0366_tkwh_TextBox/topic_85a678eb_3dis/placeHolder":"","modalcontainer_0366_tkwh_TextBox/knowledgePoints_514ba33d_f9l3/placeHolder":"","modalcontainer_0366_tkwh_GridField/analysis_f584f57a_ngxx/editor/MultiTextBox/analysis_f584f57a_judu/placeHolder":"","modalcontainer_0366_tkwh_GridField/correctAnswer_75dbdc19_kt32/editor/correctAnswer_75dbdc19_wj2x":"正确答案","modalcontainer_0366_tkwh_GridField/correctAnswer_75dbdc19_kt32/editor/TextBox/correctAnswer_75dbdc19_wj2x/placeHolder":"","modalcontainer_0366_tkwh_GridField/correctAnswer_75dbdc19_kt32/enumData/否":"否","modalcontainer_0366_tkwh_GridField/correctAnswer_75dbdc19_kt32/enumData/是":"是","modalcontainer_0366_tkwh_root-component":"","modalcontainer_0366_tkwh_root-layout":"","modalcontainer_0366_tkwh_page-header":"","modalcontainer_0366_tkwh_header-nav":"","modalcontainer_0366_tkwh_header-title-container":"","modalcontainer_0366_tkwh_page-header-title":"","modalcontainer_0366_tkwh_title":"题库维护","modalcontainer_0366_tkwh_page-header-toolbar":"","modalcontainer_0366_tkwh_button-add":"新增","modalcontainer_0366_tkwh_button-edit":"编辑","modalcontainer_0366_tkwh_button-save":"保存","modalcontainer_0366_tkwh_button-cancel":"取消","modalcontainer_0366_tkwh_main-container":"","modalcontainer_0366_tkwh_like-card-container":"","modalcontainer_0366_tkwh_basic-form-component-ref":"","modalcontainer_0366_tkwh_detail-container":"","modalcontainer_0366_tkwh_detail-section":"","modalcontainer_0366_tkwh_Section/detail-section/mainTitle":"","modalcontainer_0366_tkwh_Section/detail-section/subTitle":"","modalcontainer_0366_tkwh_detail-tab":"","modalcontainer_0366_tkwh_dgmomglsymtkmxb-tab-page":"题库明细表","modalcontainer_0366_tkwh_dgmomglsymtkmxb-component-ref":"","modalcontainer_0366_tkwh_dgmomglsymtkmxb-tab-toolbar":"","modalcontainer_0366_tkwh_dgmomglsymtkmxbAddButton":"新增","modalcontainer_0366_tkwh_dgmomglsymtkmxbRemoveButton":"删除","modalcontainer_0366_tkwh_basic-form-component":"","modalcontainer_0366_tkwh_basic-form-section":"","modalcontainer_0366_tkwh_Section/basic-form-section/mainTitle":"基本信息","modalcontainer_0366_tkwh_Section/basic-form-section/subTitle":"","modalcontainer_0366_tkwh_basic-form-layout":"","modalcontainer_0366_tkwh_topic_85a678eb_3dis":"题目","modalcontainer_0366_tkwh_MultiTextBox/topic_85a678eb_3dis/placeHolder":"","modalcontainer_0366_tkwh_topicType_8f080c09_v2df":"题目类型","modalcontainer_0366_tkwh_EnumField/topicType_8f080c09_v2df/placeHolder":"","modalcontainer_0366_tkwh_EnumField/topicType_8f080c09_v2df/enumData/0":"单选","modalcontainer_0366_tkwh_EnumField/topicType_8f080c09_v2df/enumData/1":"多选","modalcontainer_0366_tkwh_EnumField/topicType_8f080c09_v2df/enumData/2":"判断","modalcontainer_0366_tkwh_EnumField/topicType_8f080c09_v2df/enumData/3":"计算题","modalcontainer_0366_tkwh_EnumField/topicType_8f080c09_v2df/enumData/4":"解答题","modalcontainer_0366_tkwh_grade_2256338f_xhhm":"等级","modalcontainer_0366_tkwh_TextBox/grade_2256338f_xhhm/placeHolder":"","modalcontainer_0366_tkwh_knowledgePoints_514ba33d_f9l3":"知识点","modalcontainer_0366_tkwh_MultiTextBox/knowledgePoints_514ba33d_f9l3/placeHolder":"","modalcontainer_0366_tkwh_dgmomglsymtkmxb-component":"","modalcontainer_0366_tkwh_dgmomglsymtkmxb-component-layout":"","modalcontainer_0366_tkwh_dataGrid_dgmomglsymtkmxb":"","modalcontainer_0366_tkwh_DataGrid/dataGrid_dgmomglsymtkmxb/lineNumberTitle":"","modalcontainer_0366_tkwh_DataGrid/dataGrid_dgmomglsymtkmxb/OperateEditButton":"编辑","modalcontainer_0366_tkwh_DataGrid/dataGrid_dgmomglsymtkmxb/OperateDeleteButton":"删除","modalcontainer_0366_tkwh_DataGrid/dataGrid_dgmomglsymtkmxb/OperateColumn":"操作","modalcontainer_0366_tkwh_momOption_c3771d3c_3ysi":"选项","modalcontainer_0366_tkwh_GridField/momOption_c3771d3c_3ysi/editor/momOption_c3771d3c_kp20":"选项","modalcontainer_0366_tkwh_GridField/momOption_c3771d3c_3ysi/editor/TextBox/momOption_c3771d3c_kp20/placeHolder":"","modalcontainer_0366_tkwh_correctAnswer_75dbdc19_kt32":"正确答案","modalcontainer_0366_tkwh_GridField/correctAnswer_75dbdc19_kt32/enumData/0":"否","modalcontainer_0366_tkwh_GridField/correctAnswer_75dbdc19_kt32/enumData/1":"是","modalcontainer_0366_tkwh_analysis_f584f57a_ngxx":"解析","modalcontainer_0366_tkwh_GridField/analysis_f584f57a_ngxx/editor/analysis_f584f57a_judu":"解析","modalcontainer_0366_tkwh_GridField/analysis_f584f57a_ngxx/editor/TextBox/analysis_f584f57a_judu/placeHolder":""}};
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-tk-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "tklist/" + langCode + ".json";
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
