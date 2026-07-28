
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

import { Modalcontainer0740tkstjlmxwhBasicFormViewmodel } from '../../viewmodels/basicformviewmodel';
import { Modalcontainer0740tkstjlmxwhDGMOMGLSYMSTJLBRepository } from '../../models/dgmomglsymstjlbrepository';
import { Modalcontainer0740tkstjlmxwhLangService } from '../../lang/lang-pipe';

import { Modalcontainer0740tkstjlmxwhBasicFormViewmodelForm } from '../../viewmodels/form/basicformviewmodelform';
import { Modalcontainer0740tkstjlmxwhBasicFormViewmodelUIState } from '../../viewmodels/uistate/basicformviewmodeluistate';
import { FORM_RULE_PUSH_MODE } from '@farris/devkit';


@Component({
    selector: 'app-basicformcomponent',
    templateUrl: './basicformcomponent.html',
    styleUrls: ['./basicformcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'TKSTJLMXWH-05w9-component_tkstjlmxwh_basic-form-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer0740tkstjlmxwhDGMOMGLSYMSTJLBRepository },
        Modalcontainer0740tkstjlmxwhLangService,
        { provide: NAMESPACE, useValue: 'TKSTJLMXWH-05w9-component_tkstjlmxwh' },        
    
        { provide: FORM_RULE_PUSH_MODE, useValue: 'pushToVO' },
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer0740tkstjlmxwhBasicFormViewmodelForm },
        { provide: UIState, useClass: Modalcontainer0740tkstjlmxwhBasicFormViewmodelUIState },
        { provide: ViewModel, useClass: Modalcontainer0740tkstjlmxwhBasicFormViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        ]
})
export class Modalcontainer0740tkstjlmxwhBasicFormComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {

    @HostBinding('class')
    cls = 'f-struct-wrapper ';
    public viewModel: Modalcontainer0740tkstjlmxwhBasicFormViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer0740tkstjlmxwhLangService,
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
    SectionbasicformsectionMainTitle = this.langService.transform("modalcontainer_0740_tkstjlmxwh_Section/basic-form-section/mainTitle", this.lang, "基本信息");
    SectionbasicformsectionSubTitle = this.langService.transform("modalcontainer_0740_tkstjlmxwh_Section/basic-form-section/subTitle", this.lang, "");
    startTime_b7585700_n9ae_PlaceHolder = this.langService.transform("modalcontainer_0740_tkstjlmxwh_DateBox/startTime_b7585700_n9ae/placeHolder", this.lang, "");
    endTime_5f2ef118_zwbl_PlaceHolder = this.langService.transform("modalcontainer_0740_tkstjlmxwh_DateBox/endTime_5f2ef118_zwbl/placeHolder", this.lang, "");
    taskStatus_ab95b8d2_wybwEnumData = [
        {
            "name": this.langService.transform("modalcontainer_0740_tkstjlmxwh_EnumField/taskStatus_ab95b8d2_wybw/enumData/0", this.lang, "进行中"),
            "value": "0",
            "disabled": false
        },
        {
            "name": this.langService.transform("modalcontainer_0740_tkstjlmxwh_EnumField/taskStatus_ab95b8d2_wybw/enumData/1", this.lang, "已完成"),
            "value": "1",
            "disabled": false
        }
    ];
    taskStatus_ab95b8d2_wybw_PlaceHolder = this.langService.transform("modalcontainer_0740_tkstjlmxwh_EnumField/taskStatus_ab95b8d2_wybw/placeHolder", this.lang, "");
    taskNumber_c901f2db_l7gc_PlaceHolder = this.langService.transform("modalcontainer_0740_tkstjlmxwh_TextBox/taskNumber_c901f2db_l7gc/placeHolder", this.lang, "");
    stUser_51268be6_zwhs_PlaceHolder = this.langService.transform("modalcontainer_0740_tkstjlmxwh_TextBox/stUser_51268be6_zwhs/placeHolder", this.lang, "");
}