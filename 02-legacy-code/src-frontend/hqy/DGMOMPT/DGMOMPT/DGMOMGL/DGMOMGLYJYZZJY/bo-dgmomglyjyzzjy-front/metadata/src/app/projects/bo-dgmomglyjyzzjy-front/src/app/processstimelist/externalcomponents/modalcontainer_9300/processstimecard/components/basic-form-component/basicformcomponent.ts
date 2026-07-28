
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

import { Modalcontainer9300processstimecardBasicFormViewmodel } from '../../viewmodels/basicformviewmodel';
import { Modalcontainer9300processstimecardDGMOMGLHQYGXKYSJRepository } from '../../models/dgmomglhqygxkysjrepository';
import { Modalcontainer9300processstimecardLangService } from '../../lang/lang-pipe';

import { Modalcontainer9300processstimecardBasicFormViewmodelForm } from '../../viewmodels/form/basicformviewmodelform';
import { Modalcontainer9300processstimecardBasicFormViewmodelUIState } from '../../viewmodels/uistate/basicformviewmodeluistate';

@Component({
    selector: 'app-basicformcomponent',
    templateUrl: './basicformcomponent.html',
    styleUrls: ['./basicformcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'ProcesssTimeCard-172v-component_processstimecard_basic-form-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer9300processstimecardDGMOMGLHQYGXKYSJRepository },
        Modalcontainer9300processstimecardLangService,
        { provide: NAMESPACE, useValue: 'ProcesssTimeCard-172v-component_processstimecard' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer9300processstimecardBasicFormViewmodelForm },
        { provide: UIState, useClass: Modalcontainer9300processstimecardBasicFormViewmodelUIState },
        { provide: ViewModel, useClass: Modalcontainer9300processstimecardBasicFormViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        ]
})
export class Modalcontainer9300processstimecardBasicFormComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {

    @HostBinding('class')
    cls = 'f-struct-wrapper ';
    public viewModel: Modalcontainer9300processstimecardBasicFormViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer9300processstimecardLangService,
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
    SectionbasicformsectionMainTitle = this.langService.transform("modalcontainer_9300_processstimecard_Section/basic-form-section/mainTitle", this.lang, "填报信息");
    SectionbasicformsectionSubTitle = this.langService.transform("modalcontainer_9300_processstimecard_Section/basic-form-section/subTitle", this.lang, "");

    classesTime_76daa87a_d3e4_PlaceHolder = this.langService.transform("modalcontainer_9300_processstimecard_NumericBox/classesTime_76daa87a_d3e4/placeHolder", this.lang, "");
    classesTime76daa87aD3e4TextOptions = {
        "type": "number",
        "useThousands": true,
        "precision": 2,
    }
    numberOfDevices_2e948b09_f361_PlaceHolder = this.langService.transform("modalcontainer_9300_processstimecard_NumericBox/numberOfDevices_2e948b09_f361/placeHolder", this.lang, "");
    numberOfDevices2e948b09F361TextOptions = {
        "type": "number",
        "useThousands": true,
        "precision": 0,
    }
    classesNumber_644ef05b_iqws_PlaceHolder = this.langService.transform("modalcontainer_9300_processstimecard_NumericBox/classesNumber_644ef05b_iqws/placeHolder", this.lang, "");
    classesNumber644ef05bIqwsTextOptions = {
        "type": "number",
        "useThousands": true,
        "precision": 0,
    }
    processName_81d8d326_d2g3EnumData = [
        {
            "name": this.langService.transform("modalcontainer_9300_processstimecard_EnumField/processName_81d8d326_d2g3/enumData/0", this.lang, "机焊"),
            "value": "0"
        },
        {
            "name": this.langService.transform("modalcontainer_9300_processstimecard_EnumField/processName_81d8d326_d2g3/enumData/1", this.lang, "手氩"),
            "value": "1"
        },
        {
            "name": this.langService.transform("modalcontainer_9300_processstimecard_EnumField/processName_81d8d326_d2g3/enumData/2", this.lang, "机弯单R"),
            "value": "2"
        },
        {
            "name": this.langService.transform("modalcontainer_9300_processstimecard_EnumField/processName_81d8d326_d2g3/enumData/3", this.lang, "机弯双R"),
            "value": "3"
        },
        {
            "name": this.langService.transform("modalcontainer_9300_processstimecard_EnumField/processName_81d8d326_d2g3/enumData/4", this.lang, "手弯"),
            "value": "4"
        },
        {
            "name": this.langService.transform("modalcontainer_9300_processstimecard_EnumField/processName_81d8d326_d2g3/enumData/5", this.lang, "装配"),
            "value": "5"
        }
    ];
    processName_81d8d326_d2g3_PlaceHolder = this.langService.transform("modalcontainer_9300_processstimecard_EnumField/processName_81d8d326_d2g3/placeHolder", this.lang, "");
    processType_9bc7f694_e592EnumData = [
        {
            "name": this.langService.transform("modalcontainer_9300_processstimecard_EnumField/processType_9bc7f694_e592/enumData/0", this.lang, "人工工序"),
            "value": "0"
        },
        {
            "name": this.langService.transform("modalcontainer_9300_processstimecard_EnumField/processType_9bc7f694_e592/enumData/1", this.lang, "设备工序"),
            "value": "1"
        }
    ];
    processType_9bc7f694_e592_PlaceHolder = this.langService.transform("modalcontainer_9300_processstimecard_EnumField/processType_9bc7f694_e592/placeHolder", this.lang, "");
    classes_8f1a7274_c9qwEnumData = [
        {
            "name": this.langService.transform("modalcontainer_9300_processstimecard_EnumField/classes_8f1a7274_c9qw/enumData/0", this.lang, "一班"),
            "value": "0"
        },
        {
            "name": this.langService.transform("modalcontainer_9300_processstimecard_EnumField/classes_8f1a7274_c9qw/enumData/1", this.lang, "两班"),
            "value": "1"
        },
        {
            "name": this.langService.transform("modalcontainer_9300_processstimecard_EnumField/classes_8f1a7274_c9qw/enumData/2", this.lang, "三班"),
            "value": "2"
        }
    ];
    classes_8f1a7274_c9qw_PlaceHolder = this.langService.transform("modalcontainer_9300_processstimecard_EnumField/classes_8f1a7274_c9qw/placeHolder", this.lang, "");
}