
import { Component, OnInit, Injector, AfterViewInit, OnDestroy, ViewChild, HostBinding, TemplateRef, ElementRef, ViewContainerRef, NgModuleFactory, Input, ComponentRef} from '@angular/core';
import { BehaviorSubject, of, Subject } from 'rxjs';
import { map, filter, switchMap } from 'rxjs/operators';
import { Form, FrameEvent, FrameEventBus, FrameComponent, FARRIS_DEVKIT_FRAME_PROVIDERS, ViewModel, COMMAND_HANDLERS_TOKEN, FRAME_ID, FORM_METADATA_ID_TOKEN, StateMachine, BindingData, Repository, UIState, NgSubscription, Declaration, EXCEPTION_HANDLER, NAMESPACE } from '@farris/devkit';
import { FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS, ComponentManagerService } from '@farris/command-services';
import { KeybindingService } from '@farris/command-services';
import { ActivatedRoute, ParamMap, Router } from '@angular/router';
import { FrmI18nSettingService } from '@gsp-sys/rtf-common';
import { DomSanitizer } from '@angular/platform-browser';
import { WEBAPI_PREFIX_TOKEN } from '@farris/ui-common';

import { FocusInvalidService } from '@farris/command-services';

import { BefLookupRestService, DefaultComboHttpService } from '@farris/bef';
import { ServerSideToken } from '@farris/ui-lookup';
import { ComboServerSideToken } from '@farris/ui-combo-list';
import { WizardService, FarrisPageDetailComponent } from '@farris/ui-wizard';
import { LocalizationService } from "@farris/command-services";
import { __decorate, __metadata } from 'tslib';

import { Modalcontainer3371dgmomglyjyzzjyfromtBasicFormViewmodel } from '../../viewmodels/basicformviewmodel';
import { Modalcontainer3371dgmomglyjyzzjyfromtDGMOMGLYJYZZJYRepository } from '../../models/dgmomglyjyzzjyrepository';
import { Modalcontainer3371dgmomglyjyzzjyfromtLangService } from '../../lang/lang-pipe';

import { Modalcontainer3371dgmomglyjyzzjyfromtBasicFormViewmodelForm } from '../../viewmodels/form/basicformviewmodelform';
import { Modalcontainer3371dgmomglyjyzzjyfromtBasicFormViewmodelUIState } from '../../viewmodels/uistate/basicformviewmodeluistate';

@Component({
    selector: 'app-basicformcomponent',
    templateUrl: './basicformcomponent.html',
    styleUrls: ['./basicformcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'DGMOMGLYJYZZJYFromT-mkan-component_dgmomglyjyzzjyfromt_basic-form-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer3371dgmomglyjyzzjyfromtDGMOMGLYJYZZJYRepository },
        Modalcontainer3371dgmomglyjyzzjyfromtLangService,
        { provide: NAMESPACE, useValue: 'DGMOMGLYJYZZJYFromT-mkan-component_dgmomglyjyzzjyfromt' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer3371dgmomglyjyzzjyfromtBasicFormViewmodelForm },
        { provide: UIState, useClass: Modalcontainer3371dgmomglyjyzzjyfromtBasicFormViewmodelUIState },
        { provide: ViewModel, useClass: Modalcontainer3371dgmomglyjyzzjyfromtBasicFormViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        ]
})
export class Modalcontainer3371dgmomglyjyzzjyfromtBasicFormComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {

    @HostBinding('class')
    cls = 'f-struct-wrapper ';
    public viewModel: Modalcontainer3371dgmomglyjyzzjyfromtBasicFormViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer3371dgmomglyjyzzjyfromtLangService,
        private route: ActivatedRoute,
        private router: Router,
        private rootElement: ElementRef,
        private localizationService: LocalizationService,
        private frmI18nSettingService: FrmI18nSettingService,
        private focusInvalidService: FocusInvalidService,
        private sanitizer: DomSanitizer,
        public injector: Injector
    ) {
        super(injector);
        this.lang = localStorage.getItem('languageCode') || "zh-CHS";
        this.viewModel.verifycationChanged.subscribe((verifyInformations: any) => {
            this.focusInvalidService.focusInvalidInput(verifyInformations, this.rootElement);
        });

        if (this.frmI18nSettingService) {
            const i18nSetting = this.frmI18nSettingService.getSetting();
            if (i18nSetting && i18nSetting.languages && i18nSetting.languages.length > 0) {
                i18nSetting.languages.forEach((item) => {
                    this.enabledLanguageList.push({
                        code: item.code,
                        name: item.name
                    });
                });
            } else {
                console.warn("get current enable languages is null. if this occurs,please ensure the form into the framework.");
                this.enabledLanguageList.push({ "code": "en", "name": "English" });
                this.enabledLanguageList.push({ "code": "zh-CHS", "name": "中文简体" });
            }
        }
    }
    ngOnInit() {
            
        if (this.keybindingService) {
            this.viewModel.keybindingMap.forEach((keyBinding, method) => {
                this.keybindingService.register(keyBinding, () => {
                    return this.viewModel[method]();
                });
            });
        }
        this.onFormLoad(); 
    }

    ngAfterViewInit(): void {
        super.ngAfterViewInit();
    }

    ngOnDestroy(): void {
        // 增加表单的自我销毁
        this.context.dispose && this.context.dispose();
        this.context = null;
        this.subscription = null;
        this.declaration = null;
        this.wizardSer = null;
        this.keybindingService = null;
        this.langService = null;
        this.route = null;
        this.router = null;
        this.rootElement = null;
        this.localizationService = null;
        this.frmI18nSettingService = null;
        
        this.focusInvalidService = null;
        this.sanitizer = null;
        this.injector = null;
        this.enabledLanguageList = [];

    }

    handleSizeChange(size: any) {
        this.size = size;
    } 

    public onFormLoad() {
    } 
    tabsToolbarStates = {
    };
    tabsToolbarVisibleStates = {
    };
    SectionbasicformsectionMainTitle = this.langService.transform("modalcontainer_3371_dgmomglyjyzzjyfromt_Section/basic-form-section/mainTitle", this.lang, "基本信息");
    SectionbasicformsectionSubTitle = this.langService.transform("modalcontainer_3371_dgmomglyjyzzjyfromt_Section/basic-form-section/subTitle", this.lang, "");
    momLevelSort_5934ebca_phqzEnumData = [
        {
            "name": this.langService.transform("modalcontainer_3371_dgmomglyjyzzjyfromt_EnumField/momLevelSort_5934ebca_phqz/enumData/0", this.lang, "制造标准"),
            "value": "0"
        },
        {
            "name": this.langService.transform("modalcontainer_3371_dgmomglyjyzzjyfromt_EnumField/momLevelSort_5934ebca_phqz/enumData/1", this.lang, "检验标准"),
            "value": "1"
        },
        {
            "name": this.langService.transform("modalcontainer_3371_dgmomglyjyzzjyfromt_EnumField/momLevelSort_5934ebca_phqz/enumData/2", this.lang, "制造/检验标准"),
            "value": "2"
        }
    ];
    momLevelSort_5934ebca_phqz_PlaceHolder = this.langService.transform("modalcontainer_3371_dgmomglyjyzzjyfromt_EnumField/momLevelSort_5934ebca_phqz/placeHolder", this.lang, "");
    momLevelType_ada98b78_4chtEnumData = [
        {
            "name": this.langService.transform("modalcontainer_3371_dgmomglyjyzzjyfromt_EnumField/momLevelType_ada98b78_4cht/enumData/0", this.lang, "法规"),
            "value": "0"
        },
        {
            "name": this.langService.transform("modalcontainer_3371_dgmomglyjyzzjyfromt_EnumField/momLevelType_ada98b78_4cht/enumData/1", this.lang, "行业标准"),
            "value": "1"
        },
        {
            "name": this.langService.transform("modalcontainer_3371_dgmomglyjyzzjyfromt_EnumField/momLevelType_ada98b78_4cht/enumData/2", this.lang, "公司标准"),
            "value": "2"
        },
        {
            "name": this.langService.transform("modalcontainer_3371_dgmomglyjyzzjyfromt_EnumField/momLevelType_ada98b78_4cht/enumData/3", this.lang, "国标"),
            "value": "3"
        },
        {
            "name": this.langService.transform("modalcontainer_3371_dgmomglyjyzzjyfromt_EnumField/momLevelType_ada98b78_4cht/enumData/4", this.lang, "欧标"),
            "value": "4"
        },
        {
            "name": this.langService.transform("modalcontainer_3371_dgmomglyjyzzjyfromt_EnumField/momLevelType_ada98b78_4cht/enumData/5", this.lang, "阿斯米"),
            "value": "5"
        },
        {
            "name": this.langService.transform("modalcontainer_3371_dgmomglyjyzzjyfromt_EnumField/momLevelType_ada98b78_4cht/enumData/6", this.lang, "民用核电 "),
            "value": "6"
        },
        {
            "name": this.langService.transform("modalcontainer_3371_dgmomglyjyzzjyfromt_EnumField/momLevelType_ada98b78_4cht/enumData/7", this.lang, "硬度壁厚"),
            "value": "7"
        }
    ];
    momLevelType_ada98b78_4cht_PlaceHolder = this.langService.transform("modalcontainer_3371_dgmomglyjyzzjyfromt_EnumField/momLevelType_ada98b78_4cht/placeHolder", this.lang, "");
    momLLevelCode_bd969e5c_c516_PlaceHolder = this.langService.transform("modalcontainer_3371_dgmomglyjyzzjyfromt_TextBox/momLLevelCode_bd969e5c_c516/placeHolder", this.lang, "");
    momLevelName_2eed3336_vmyu_PlaceHolder = this.langService.transform("modalcontainer_3371_dgmomglyjyzzjyfromt_TextBox/momLevelName_2eed3336_vmyu/placeHolder", this.lang, "");
}